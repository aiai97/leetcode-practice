package org.fulfillrouter.algomasterio.lld.todo.classrelationship;

public class Alert {
    private final String message;
    private final String severity;

    public Alert(String message, String severity) {
        this.message = message;
        this.severity = severity;
    }
}

class AlertFormater{
    public String format(Alert alert) {
//        return "[" + alert.severity + "] " + alert.message;
        return "";
    }
}

class AlertSender{
    private int count;
    private String last = "NONE"; // keep the latest warning
    public void send(Alert alert) {
        // Logic to send the alert (e.g., email, SMS, etc.)

//        System.out.println("Sending alert: " + alert.message);
    }

    public String preview(String message, String severity) {
        Alert alert = new Alert(message, severity);
        AlertFormater formater = new AlertFormater();
        return formater.format(alert);
    }
}