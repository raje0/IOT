/*Q. 1 Write a Java Program to implement State Pattern for Gumball Machine. 
Create instance variable that holds current state from there, we just need to handle all 
actions, behaviors and state transition that can happen */

interface State {
    void insertQuarter();
    void ejectQuarter();
    void turnCrank();
    void dispense();
}

class NoQuarterState implements State {
    GumballMachine machine;

    NoQuarterState(GumballMachine m) {
        this.machine = m;
    }

    public void insertQuarter() {
        System.out.println("You inserted a quarter");
        machine.setState(machine.hasQuarterState);
    }

    public void ejectQuarter() {
        System.out.println("You haven't inserted a quarter");
    }

    public void turnCrank() {
        System.out.println("Turned crank but no quarter");
    }

    public void dispense() {
        System.out.println("Insert quarter first");
    }
}

class HasQuarterState implements State {
    GumballMachine machine;

    HasQuarterState(GumballMachine m) {
        this.machine = m;
    }

    public void insertQuarter() {
        System.out.println("Already inserted a quarter");
    }

    public void ejectQuarter() {
        System.out.println("Quarter returned");
        machine.setState(machine.noQuarterState);
    }

    public void turnCrank() {
        System.out.println("You turned the crank");
        machine.setState(machine.soldState);
    }

    public void dispense() {
        System.out.println("No gumball dispensed");
    }
}

class SoldState implements State {
    GumballMachine machine;

    SoldState(GumballMachine m) {
        this.machine = m;
    }

    public void insertQuarter() {
        System.out.println("Wait, dispensing in progress");
    }

    public void ejectQuarter() {
        System.out.println("Already turned the crank");
    }

    public void turnCrank() {
        System.out.println("Turning twice doesn't get another gumball");
    }

    public void dispense() {
        System.out.println("A gumball comes rolling out");
        machine.releaseBall();
        if (machine.count == 0) {
            machine.setState(machine.soldOutState);
        } else {
            machine.setState(machine.noQuarterState);
        }
    }
}

class SoldOutState implements State {
    GumballMachine machine;

    SoldOutState(GumballMachine m) {
        this.machine = m;
    }

    public void insertQuarter() {
        System.out.println("Machine is sold out");
    }

    public void ejectQuarter() {
        System.out.println("No quarter to eject");
    }

    public void turnCrank() {
        System.out.println("Turned crank but no gumballs");
    }

    public void dispense() {
        System.out.println("No gumball dispensed");
    }
}

class GumballMachine {
    State soldOutState;
    State noQuarterState;
    State hasQuarterState;
    State soldState;

    State state;
    int count;

    GumballMachine(int count) {
        soldOutState = new SoldOutState(this);
        noQuarterState = new NoQuarterState(this);
        hasQuarterState = new HasQuarterState(this);
        soldState = new SoldState(this);

        this.count = count;

        if (count > 0) state = noQuarterState;
        else state = soldOutState;
    }

    void insertQuarter() {
        state.insertQuarter();
    }

    void ejectQuarter() {
        state.ejectQuarter();
    }

    void turnCrank() {
        state.turnCrank();
        state.dispense();
    }

    void setState(State s) {
        state = s;
    }

    void releaseBall() {
        if (count > 0) count--;
    }
}

public class Q1 {
    public static void main(String[] args) {
        GumballMachine machine = new GumballMachine(2);

        machine.insertQuarter();
        machine.turnCrank();

        machine.insertQuarter();
        machine.turnCrank();

        machine.insertQuarter();
        machine.turnCrank();
    }
}
