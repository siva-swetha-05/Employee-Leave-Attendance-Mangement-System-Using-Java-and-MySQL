public class TestLeave {
    public static void main(String[] args){
        LeaveDAO dao = new LeaveDAO();
        Leave leave = new Leave(1, 101, "Casual Leave", "2026-12-15","2026-12-16");
        dao.applyLeave(leave);
        dao.viewLeaves();
    }
    
}
