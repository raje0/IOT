/*Q.1 Write a Java Program to implement Observer Design Pattern for number conversion. 
Accept a number in Decimal form and represent it in Hexadecimal, Octal and Binary. 
Change the Number and it reflects in other forms also  */

import java.util.*;

class Subject {
    private List<Observer> observers = new ArrayList<>();
    private int number;

    void addObserver(Observer o) {
        observers.add(o);
    }

    void setNumber(int number) {
        this.number = number;
        notifyAllObservers();
    }

    int getNumber() {
        return number;
    }

    void notifyAllObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }
}

abstract class Observer {
    protected Subject subject;
    abstract void update();
}

class HexObserver extends Observer {
    HexObserver(Subject subject) {
        this.subject = subject;
        subject.addObserver(this);
    }
    void update() {
        System.out.println("Hex: " + Integer.toHexString(subject.getNumber()));
    }
}

class OctObserver extends Observer {
    OctObserver(Subject subject) {
        this.subject = subject;
        subject.addObserver(this);
    }
    void update() {
        System.out.println("Oct: " + Integer.toOctalString(subject.getNumber()));
    }
}

class BinObserver extends Observer {
    BinObserver(Subject subject) {
        this.subject = subject;
        subject.addObserver(this);
    }
    void update() {
        System.out.println("Bin: " + Integer.toBinaryString(subject.getNumber()));
    }
}

public class Q1 {
    public static void main(String[] args) {
        Subject subject = new Subject();

        new HexObserver(subject);
        new OctObserver(subject);
        new BinObserver(subject);

        subject.setNumber(10);
        System.out.println();
        subject.setNumber(25);
    }
}
