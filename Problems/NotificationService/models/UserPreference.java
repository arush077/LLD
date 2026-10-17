package Problems.NotificationService.models;
import java.util.*;

public class UserPreference {
    // Maintaining user preference list array over here 
    public List<Channel> userPreferenceChannels = new ArrayList<>();

    public void setPreference(Channel notificationChannel){
        userPreferenceChannels.add(notificationChannel);
    }
    
}
