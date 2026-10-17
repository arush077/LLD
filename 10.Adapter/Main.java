// 3rdPartyClass / Adaptee Class
class PaymentGateway {
    public String makePayment(String amount) {
        return "SUCCESS";
    }
}

// Target Class ko interface banadiya and then its implementation will be present in adapters
interface PaymentService {
    boolean pay(int amount);
}

// Adapter (will have the implementation of the targetClass methods)
// IMP : Adapter IS-A (implements) TargetClass + Adapter HAS-A 3rdPartyClass(Adaptee Class)
class PaymentAdapter implements PaymentService {

    private PaymentGateway gateway = new PaymentGateway();

    @Override
    public boolean pay(int amount) {
        // Convert int → String
        String amountString = String.valueOf(amount);
        // Call third-party method
        String result = gateway.makePayment(amountString);
        // Convert String → boolean
        return result.equals("SUCCESS");
    }
}


public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentAdapter();
        boolean result = service.pay(500);
        System.out.println(result);
    }
}