package Problems.NotificationService.strategy.types;

public class OrderCreatedStrategy implements TemplateStrategy {
    public String createTemplate(String msg){
        String template = "Hi " + msg + " Order has been placed";
        return template;
    }
}
