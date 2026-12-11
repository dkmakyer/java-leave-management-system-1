import java.time.LocalDate;

public abstract class LeaveRequest {
    private int id;
    private int employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveStatus status;

    public abstract boolean requiresMedicalCertificate();
    public abstract String getLeaveType();

    public LeaveRequest(int id, int employeeId, LocalDate startDate, LocalDate endDate, LeaveStatus status){
        this.id = id;
        this.employeeId = employeeId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getEmployeeId(){
        return this.employeeId ;
    }

    public void setEmployeeId(int employeeId){
        this.employeeId = employeeId;
    }

    public LocalDate getStartDate(){
        return this.startDate;
    }

    public void setStartDate(LocalDate startDate){
        this.startDate = startDate;
    }

    public LocalDate getEndDate(){
        return this.endDate;
    }

    public void setEndDate(LocalDate endDate){
        this.endDate = endDate;
    }

    public LeaveStatus getStatus(){
        return this.status;
    }

    public void setStatus(LeaveStatus status){
        this.status = status;
    }

}
