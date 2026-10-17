// 3rd party class
class PaymentGateway {
    public String makePayment(String amount) {
        return "SUCCESS";
    }
}

// Our Target class
class PaymentService {

    private PaymentGateway gateway = new PaymentGateway();
    public boolean pay(int amount) {
        // PaymentGateway wants String
        String result = gateway.makePayment(String.valueOf(amount));
        // PaymentGateway returns String
        // but PaymentService wants boolean
        return result.equals("SUCCESS");
    }
}


// Main Class
public class WithoutAdapter {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        boolean result = service.pay(500);
        System.out.println(result);
    }
}