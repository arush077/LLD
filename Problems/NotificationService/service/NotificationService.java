package Problems.NotificationService.service;
import Problems.NotificationService.models.Channel;
import Problems.NotificationService.models.Type;
import Problems.NotificationService.models.UserPreference;
import Problems.NotificationService.strategy.channels.EmailNotificationStrategy;
import Problems.NotificationService.strategy.channels.NotificationStrategy;
import Problems.NotificationService.strategy.channels.PushNotificationStrategy;
import Problems.NotificationService.strategy.channels.SMSNotificationStrategy;
import Problems.NotificationService.strategy.types.*;


import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class NotificationService {
    private Map<Channel, NotificationStrategy> ChannelStrategyMapping = new HashMap<>();
    private Map<Type, TemplateStrategy>  TypeStrategyMapping = new HashMap<>();

    public NotificationService(){
        //Setting the mappings initially only in the constructor
        ChannelStrategyMapping.put(Channel.EMAIL,new EmailNotificationStrategy());
        ChannelStrategyMapping.put(Channel.SMS,new SMSNotificationStrategy());
        ChannelStrategyMapping.put(Channel.PUSH,new PushNotificationStrategy());

        //Setting the mappings initially only in the constructor
        TypeStrategyMapping.put(Type.ORDER_CREATED, new OrderCreatedStrategy());
        TypeStrategyMapping.put(Type.ORDER_CREATED, new OrderDispatchedStrategy());
        TypeStrategyMapping.put(Type.ORDER_CREATED, new OrderDeliveredStrategy());
    }

    public void send(String msg, UserPreference userPreference, Type type){
        List<Channel> userPreferenceList = userPreference.userPreferenceChannels;

        for(int i=0;i<userPreferenceList.size();i++){
            Channel notificationChannel = userPreferenceList.get(i);
            //Lets get the strategy of this channel from the channel enum from the map : ChannelStrategyMapping
            NotificationStrategy notificationStrategy = ChannelStrategyMapping.get(notificationChannel);

            //Lets create template 
            // First lets get the strategy from the map 
            TemplateStrategy templateStrategy =  TypeStrategyMapping.get(type);
            String templateString = templateStrategy.createTemplate(msg);

            notificationStrategy.sendNotification(templateString);
        }

    }
}
