public class Bug {

    String bugId;
    String summary;
    String severity;
    String priority;
    String status;

    public void showBug() {
        System.out.println(bugId + " - " + summary + " - " + severity + " - " + priority + " - " + status);
    }
}