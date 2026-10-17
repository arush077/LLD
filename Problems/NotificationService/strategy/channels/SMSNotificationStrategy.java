package Problems.NotificationService.strategy.channels;

public class SMSNotificationStrategy implements NotificationStrategy{
    public void sendNotification(String message){
        System.out.println("Sending notification via sms :" + message);
    }
}