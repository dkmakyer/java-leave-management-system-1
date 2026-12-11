import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LeaveManagementSystem {
    public static final String EMPLOYEES_FILE = "employees.csv";
    public static final String LEAVE_REQUEST_FILE = "leave_request.csv";

    private LeaveTracker leaveTracker;
    private LeaveFileManager leaveFileManager;

    public LeaveManagementSystem(LeaveTracker leaveTracker, LeaveFileManager leaveFileManager){
        this.leaveTracker = leaveTracker;
        this.leaveFileManager = leaveFileManager;
    }

    public void startApp(){
        boolean isStarted = true;
        Scanner scanner = new Scanner(System.in);

        List<Employee> employeeList;
        List<LeaveRequest> leaveRequestList;

        try{
            employeeList = leaveFileManager.loadEmployees(EMPLOYEES_FILE);
            leaveRequestList = leaveFileManager.loadLeaveRequests(LEAVE_REQUEST_FILE);

            for(Employee employee : employeeList){
                leaveTracker.addEmployee(employee);
            }

            for(LeaveRequest request : leaveRequestList){
                leaveTracker.addLeaveRequest(request);
            }

        }catch(IOException e){
            System.out.println("No existing data found. Starting fresh.\n" + e.getMessage());
        }

        while(isStarted){
            printMenu();
            String action = scanner.nextLine();

            switch(action){
                case "1" : {
                    System.out.println("----Add Employee----");
                    System.out.println("Employee ID?");
                    int employeeId = Integer.parseInt(scanner.nextLine());

                    System.out.println("Employee Full-name?");
                    String fullName = scanner.nextLine();

                    System.out.println("Employee Email?");
                    String email = scanner.nextLine();

                    System.out.println("Employee Department?");
                    String department = scanner.nextLine();

                    leaveTracker.addEmployee(new Employee(employeeId, fullName, email, department));
                    System.out.println("Employee Successfully added.");

                    break;
                }
                case "2" : {
                    System.out.println("---Add Leave Request---");
                    int leaveId = leaveTracker.getLeaveRequests().size() + 1;

                    System.out.println("Employee Id?");
                    int employeeId = Integer.parseInt(scanner.nextLine());

                    System.out.println("Start Date?");
                    LocalDate startDate = LocalDate.parse(scanner.nextLine());

                    System.out.println("End Date?");
                    LocalDate endDate = LocalDate.parse(scanner.nextLine());

                    System.out.println("Leave type. sick or annual?");
                    String leaveType = scanner.nextLine().toUpperCase();

                    LeaveStatus leaveStatus = LeaveStatus.PENDING;

                    LeaveRequest request;
                    if(leaveType.equals("SICK")){
                        request = new SickLeaveRequest(leaveId, employeeId, startDate, endDate, leaveStatus);
                    }else{
                        request = new AnnualLeaveRequest(leaveId, employeeId, startDate, endDate, leaveStatus);
                    }

                    boolean isValidRequest = leaveTracker.isLeaveRequestValid(request);

                    if(isValidRequest){
                        leaveTracker.addLeaveRequest(request);
                        System.out.println("Leave Request created.");
                    }else{
                        System.out.println("request invalid. time mismatch");
                    }
                    break;
                }
                case "3" : {
                    System.out.println("---View Leave Request for Employee---");

                    System.out.println("Employee Id?");
                    int employeeId = Integer.parseInt(scanner.nextLine());

                    List<LeaveRequest> requests = leaveTracker.getLeaveRequestsForEmployee(employeeId);
                    String employeeName = leaveTracker.getEmployeeNameById(employeeId);
                    if(requests.isEmpty()){
                        System.out.println("No leave request found");
                    }else{
                        System.out.println("found " + requests.size() + " request(s) for employee named " + employeeName+ ".");
                        for(LeaveRequest leaveRequest : requests){
                            System.out.println(leaveRequest.getEmployeeId() + ", " + leaveRequest.getLeaveType() + ", " + leaveRequest.getStatus() + ", " + leaveRequest.getStartDate() + ", " +leaveRequest.getEndDate());
                        }
                    }
                    break;
                }
                case "4" : {
                    List<Employee> employees = leaveTracker.getEmployees();
                    List<LeaveRequest> leaveRequests = leaveTracker.getLeaveRequests();

                    try{
                        leaveFileManager.saveEmployees(employees, EMPLOYEES_FILE);
                        leaveFileManager.saveLeaveRequests(leaveRequests, LEAVE_REQUEST_FILE);
                    }catch(IOException e){
                        System.out.println("Error occurred during saving");
                    }

                    isStarted = false;
                    System.out.println("Saving and exiting");
                    break;
                }
                default : {
                    System.out.println("invalid choice. choose between 1, 2, 3, 4 \n");
                    break;
                }
            }
        }

        scanner.close();
    }

    public void printMenu(){
        System.out.println("-------Leave Management System---------");
        System.out.println("1. Add Employee");
        System.out.println("2. Add Leave Request");
        System.out.println("3. View Leave Request for Employee");
        System.out.println("4. Save And Exit");
        System.out.println("Input what you are here for");
    }
}
