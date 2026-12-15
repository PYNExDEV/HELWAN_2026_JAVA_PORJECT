import java.time.LocalDate;

public class report_manager {

    private MetroDatabase db;
    private PermissionChecker auth;


    public report_manager(MetroDatabase db, PermissionChecker auth) {
        this.db = db;
        this.auth=auth;
    }
    private void getTripReport(LocalDate date, MetroLine line,ServiceStatus status){
        requireAdmin();


    }
    private void getTicketSalesByJourney(){
        requireAdmin();
    }

    private void calculateRevenue(LocalDateTime start, LocalDateTime end){
        requireAdmin();
    }

} 