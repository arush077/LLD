package Problems.NotificationService.strategy.channels;

public class PushNotificationStrategy implements NotificationStrategy{
    public void sendNotification(String message){
        System.out.println("Sending notification via push :" + message);
    }
}

