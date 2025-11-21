// Q.1 Write a Java Program to implement Factory method for Pizza Store with createPizza(), 
// orederPizza(), prepare(), Bake(), cut(), box(). Use this to create variety of pizza’s 
// like NyStyleCheesePizza, ChicagoStyleCheesePizza etc.

abstract class Pizza {
    String name;
    void prepare() {
        System.out.println(name + " Preparing");
    }
    void bake() {
        System.out.println(name + " Baking");
    }
    void cut() {
        System.out.println(name + " Cutting");
    }
    void box() {
        System.out.println(name + " Boxing");
    }
}

class NYStyleCheesePizza extends Pizza {
    NYStyleCheesePizza() {
        name = "NY Style Cheese Pizza";
    }
}

class ChicagoStyleCheesePizza extends Pizza {
    ChicagoStyleCheesePizza() {
        name = "Chicago Style Cheese Pizza";
    }
}

abstract class PizzaStore {
    public Pizza orderPizza(String type) {
        Pizza pizza = createPizza(type);
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }
    protected abstract Pizza createPizza(String type);
}

class NYPizzaStore extends PizzaStore {
    protected Pizza createPizza(String type) {
        if (type.equals("cheese")) {
            return new NYStyleCheesePizza();
        }
        return null;
    }
}

class ChicagoPizzaStore extends PizzaStore {
    protected Pizza createPizza(String type) {
        if (type.equals("cheese")) {
            return new ChicagoStyleCheesePizza();
        }
        return null;
    }
}

public class Q1 {
    public static void main(String[] args) {
        PizzaStore ny = new NYPizzaStore();
        PizzaStore chicago = new ChicagoPizzaStore();

        ny.orderPizza("cheese");
        System.out.println();
        chicago.orderPizza("cheese");
    }
}
