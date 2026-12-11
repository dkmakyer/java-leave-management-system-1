import java.io.IOException;

public class Main {
    public static void main(String[] args){
        LeaveTracker leaveTracker = new LeaveTracker();
        LeaveFileManager leaveFileManager = new LeaveFileManager();

        LeaveManagementSystem leaveManagementSystem = new LeaveManagementSystem(leaveTracker, leaveFileManager);

        leaveManagementSystem.startApp();

    }
}
