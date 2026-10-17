package Problems.NotificationService.strategy.types;

public class OrderDeliveredStrategy implements TemplateStrategy {
    public String createTemplate(String msg){
        String template = "Hi " + msg + " Order has been Delivered";
        return template;
    }
}


