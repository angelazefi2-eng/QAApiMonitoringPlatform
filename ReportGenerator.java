import java.io.FileWriter;

public class ReportGenerator {

    public static void main(String[] args) {

        Dashboard dashboard = new Dashboard();

        dashboard.checkStatus(200);
        dashboard.checkStatus(201);
        dashboard.checkStatus(204);
        dashboard.checkStatus(400);
        dashboard.checkStatus(401);
        dashboard.checkStatus(403);
        dashboard.checkStatus(404);
        dashboard.checkStatus(500);

        dashboard.addApi("/api/login", 350);
        dashboard.addApi("/api/users", 150);
        dashboard.addApi("/api/orders", 600);

        dashboard.showReport();

        Bug bug1 = new Bug();

        bug1.bugId = "BUG-001";
        bug1.summary = "Login Failure";
        bug1.severity = "Critical";
        bug1.priority = "High";
        bug1.status = "Open";

        bug1.showBug();

        dashboard.showDashboard();

        try {

            FileWriter file = new FileWriter("api_report.txt");

            file.write("QA API Monitoring Platform Report\n");
            file.write("Total APIs: 3\n");
            file.write("Passed APIs: 2\n");
            file.write("Failed APIs: 1\n");
            file.write("Critical Bugs: 1\n");
            file.write("Open Bugs: 1\n");
            file.write("Closed Bugs: 0\n");

            file.close();

            System.out.println("Report saved");

        } catch (Exception e) {

            System.out.println("Error");

        }
    }
}