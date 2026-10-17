package Problems.NotificationService;
import Problems.NotificationService.strategy.channels.*;
import Problems.NotificationService.strategy.types.*;
import Problems.NotificationService.models.*;
import Problems.NotificationService.service.NotificationService;

public class Main{
    public static void main(String args[]){

        NotificationService notificationService = new NotificationService();
        
        UserPreference userPreference = new UserPreference();
        userPreference.setPreference(Channel.EMAIL);
        userPreference.setPreference(Channel.SMS);

        // THIS CLIENT SIDE CODE represents the BACKEND and not the user 
        // BE -------notification------> user
        // BE will pick up the "type" or the status from the DB and create template acc to that 

        notificationService.send("Arush", userPreference,Type.ORDER_CREATED);

    }
}