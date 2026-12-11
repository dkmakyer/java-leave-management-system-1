import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class LeaveTracker {
    private List<Employee> employees;
    private List<LeaveRequest> leaveRequests;

    public LeaveTracker(){
        this.employees = new ArrayList<>();
        this.leaveRequests = new ArrayList<>();
    }

    public void addEmployee(Employee employee){
        this.employees.add(employee);
    }

    public void addLeaveRequest(LeaveRequest leaveRequest){
        this.leaveRequests.add(leaveRequest);
    }

    public List<Employee> getEmployees(){
        return this.employees;
    }

    public List<LeaveRequest> getLeaveRequests(){
        return this.leaveRequests;
    }

    public List<LeaveRequest> getLeaveRequestsForEmployee(int employeeId){
        List<LeaveRequest> currentRequests = new ArrayList<>();
        for(LeaveRequest request : leaveRequests){
            if(request.getEmployeeId() == employeeId){
                currentRequests.add(request);
            }
        }
        return currentRequests;
    }

    public String getEmployeeNameById(int employeeId){
        List<Employee> employeeList = this.getEmployees();
        for(Employee employee : employeeList){
            if(employee.getId() == employeeId){
                return employee.getFullName();
            }
        }
        return "Unknown employee (ID: " + employeeId + " ).";
    }

    public boolean isLeaveRequestValid(LeaveRequest request){
        LocalDate startDate = request.getStartDate();
        LocalDate endDate = request.getEndDate();
        LocalDate now = LocalDate.now();

        boolean isValidEndDate = !endDate.isBefore(startDate);
        boolean isValidStartDate = !startDate.isBefore(now);

        return isValidStartDate && isValidEndDate;
    }
}
