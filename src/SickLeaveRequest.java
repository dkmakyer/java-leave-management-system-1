import java.time.LocalDate;

public class SickLeaveRequest extends LeaveRequest{

    public SickLeaveRequest(int id, int employeeId, LocalDate startDate, LocalDate endDate, LeaveStatus status){
        super(id, employeeId, startDate, endDate, status);
    }

    @Override
    public boolean requiresMedicalCertificate(){
        return true;
    }

    @Override
    public String getLeaveType(){ return "SICK";}
}
