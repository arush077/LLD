package Problems.NotificationService.strategy.types;

public class OrderDispatchedStrategy implements TemplateStrategy {
    public String createTemplate(String msg){
        String template = "Hi " + msg + " Order has been Dispatched";
        return template;
    }
}
