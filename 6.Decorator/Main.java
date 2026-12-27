
//-------------------------------------------------Product and its concrete impl (for setting the base)--------------------------------------//
// Base Interface
interface Pizza {
    public int cost();
}

// Concrete Product (for setting the base on top of which we need to decorate)
class PlainPizza implements Pizza {
    public int cost(){ return 100; }
};


//-------------------------------------------------Decorator and its concrete impl ------------------------------------------------------//

// -------------------------------------------------
// Decorator and its concrete implementations
// -------------------------------------------------

// Decorator (has-a + is-a both the interface of the base class)
abstract class PizzaDecorator implements Pizza {

    protected Pizza BasePizza;

    public PizzaDecorator(Pizza pizza) {
        this.BasePizza = pizza;
    }
}


// Onion topping
class OnionTopping extends PizzaDecorator {

    public OnionTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public int cost() {
        return BasePizza.cost() + 30; // Parent ka variable use ho raha hai
    }
}


// Tomato topping
class TomatoTopping extends PizzaDecorator {

    public TomatoTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public int cost() {
        return BasePizza.cost() + 20; // Parent ka variable use ho raha hai
    }
}


// -------------------------------------------------
// Main
// -------------------------------------------------

public class Main {

    public static void main(String[] args) {

        // 1. Manual decoration
        // First make the base
        PlainPizza base = new PlainPizza();
        // Then decorate
        OnionTopping onion = new OnionTopping(base);
        TomatoTopping tomatoOnionPizza = new TomatoTopping(onion);

        System.out.println("Cost1: " + tomatoOnionPizza.cost());


        // 2. Nested decoration

        Pizza pizza = new TomatoTopping( new OnionTopping( new PlainPizza()) );

        System.out.println( "Cost2: " + pizza.cost());
    }
}