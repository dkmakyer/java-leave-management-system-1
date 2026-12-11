import java.time.LocalDate;

public class AnnualLeaveRequest extends LeaveRequest{

    public AnnualLeaveRequest(int id, int employeeId, LocalDate startDate, LocalDate endDate, LeaveStatus status){
        super(id, employeeId, startDate, endDate, status);
    }

    @Override
    public boolean requiresMedicalCertificate(){
        return false;
    }

    @Override
    public String getLeaveType(){
        return "ANNUAL";
    }
}
