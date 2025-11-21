/*
Q.1 Write a Java Program to implement Strategy Pattern for Duck Behavior. Create   
instance variable that holds current state of Duck from there, we just need to handle 
all Flying Behaviors and Quack Behavior
 */

interface FlyBehavior {
    void fly();
}

interface QuackBehavior {
    void quack();
}

class FlyWithWings implements FlyBehavior {
    public void fly() {
        System.out.println("Flying with wings");
    }
}

class FlyNoWay implements FlyBehavior {
    public void fly() {
        System.out.println("Cannot fly");
    }
}

class QuackSound implements QuackBehavior {
    public void quack() {
        System.out.println("Quack!");
    }
}

class MuteQuack implements QuackBehavior {
    public void quack() {
        System.out.println("Silent");
    }
}

class Duck {
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    Duck(FlyBehavior f, QuackBehavior q) {
        this.flyBehavior = f;
        this.quackBehavior = q;
    }

    void performFly() {
        flyBehavior.fly();
    }

    void performQuack() {
        quackBehavior.quack();
    }

    void setFlyBehavior(FlyBehavior fb) {
        this.flyBehavior = fb;
    }

    void setQuackBehavior(QuackBehavior qb) {
        this.quackBehavior = qb;
    }
}

public class Q1 {
    public static void main(String[] args) {
        Duck d = new Duck(new FlyWithWings(), new QuackSound());
        d.performFly();
        d.performQuack();

        d.setFlyBehavior(new FlyNoWay());
        d.setQuackBehavior(new MuteQuack());

        d.performFly();
        d.performQuack();
    }
}
