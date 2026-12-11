import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class LeaveFileManager {
    public void saveEmployees(List<Employee> employees, String filePath) throws IOException{
        Path path = Paths.get(filePath);
        List<String> employeesToSave = new ArrayList<>();
        for(Employee employee : employees){
            String currentEmployee = employee.getId() + "," + employee.getFullName() + "," + employee.getEmail() + "," + employee.getDepartment();
            employeesToSave.add(currentEmployee);
        }
        Files.write(path, employeesToSave);
    }

    public List<Employee> loadEmployees(String filePath) throws IOException{
        Path path = Paths.get(filePath);
        List<String> currentEmployeesData = Files.readAllLines(path);
        List<Employee> loadedEmployees = new ArrayList<>();
        for(String currentEmployeeData : currentEmployeesData){
            String[] currentEmployee = currentEmployeeData.split(",");
            Employee extractedEmployee = new Employee(Integer.parseInt(currentEmployee[0]), currentEmployee[1], currentEmployee[2], currentEmployee[3]);
            loadedEmployees.add(extractedEmployee);
        }

        return loadedEmployees;
    }


    public void saveLeaveRequests(List<LeaveRequest> requests, String filepath) throws IOException{
        Path path = Paths.get(filepath);
        List<String> leaveRequestsToSave = new ArrayList<>();
        for(LeaveRequest request : requests){
            leaveRequestsToSave.add(request.getId() + "," + request.getEmployeeId() + "," + request.getStartDate().toString() + "," + request.getEndDate().toString() + "," + request.getStatus().toString() + "," + request.getLeaveType());
        }
        Files.write(path, leaveRequestsToSave);
    }

    public List<LeaveRequest> loadLeaveRequests(String filePath) throws IOException{
        Path path = Paths.get(filePath);
        List<String> loadedStringRequests =  Files.readAllLines(path);
        List<LeaveRequest> extractedRequests = new ArrayList<>();
        for(String request : loadedStringRequests){
            String[] loadedRequests = request.split(",");
            LeaveStatus status = LeaveStatus.valueOf(loadedRequests[4]);
            LeaveRequest currentRequest;
            if(loadedRequests[5].equals("SICK")){
                currentRequest = new SickLeaveRequest(Integer.parseInt(loadedRequests[0]), Integer.parseInt(loadedRequests[1]), LocalDate.parse(loadedRequests[2]), LocalDate.parse(loadedRequests[3]), status);
            }else{
                currentRequest = new AnnualLeaveRequest(Integer.parseInt(loadedRequests[0]), Integer.parseInt(loadedRequests[1]), LocalDate.parse(loadedRequests[2]), LocalDate.parse(loadedRequests[3]), status);
            }
            extractedRequests.add(currentRequest);
        }

        return extractedRequests;
    }
}
