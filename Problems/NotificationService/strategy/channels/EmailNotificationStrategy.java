package Problems.NotificationService.strategy.channels;

public class EmailNotificationStrategy implements NotificationStrategy{
    public void sendNotification(String message){
        System.out.println("Sending notification via email :" + message);
    }
}
