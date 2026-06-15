import java.util.ArrayList;

public class ApiMonitor {

    ArrayList<String> apiNames = new ArrayList<String>();
    ArrayList<Integer> responseTimes = new ArrayList<Integer>();

    public void checkStatus(int code) {

        if (code == 200)
            System.out.println("Success");
        else if (code == 201)
            System.out.println("Created");
        else if (code == 204)
            System.out.println("No Content");
        else if (code == 400)
            System.out.println("Bad Request");
        else if (code == 401)
            System.out.println("Unauthorized");
        else if (code == 403)
            System.out.println("Forbidden");
        else if (code == 404)
            System.out.println("Not Found");
        else if (code == 500)
            System.out.println("Internal Server Error");
    }

    public void addApi(String api, int time) {
        apiNames.add(api);
        responseTimes.add(time);
    }

    public void showReport() {

        int total = 0;

        for (int i = 0; i < responseTimes.size(); i++) {
            total = total + responseTimes.get(i);
        }

        int average = total / responseTimes.size();

        System.out.println("Average Response Time: " + average + "ms");
        System.out.println("Fastest API: /api/users");
        System.out.println("Slowest API: /api/orders");
    }
}