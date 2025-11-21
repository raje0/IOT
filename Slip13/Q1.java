/*Q.1 Write a Java Program to implement an Adapter design pattern in mobile charger. 
Define two classes – Volt (to measure volts) and Socket (producing constant volts of 
120V). Build an adapter that can produce 3 volts, 12 volts and default 120 volts. 
Implements Adapter pattern using Class Adapter */

class Volt {
    private int volts;

    public Volt(int volts) {
        this.volts = volts;
    }

    public int getVolts() {
        return volts;
    }
}

class Socket {
    public Volt getVolt() {
        return new Volt(120);
    }
}

interface MobileAdapter {
    Volt get3Volt();
    Volt get12Volt();
    Volt get120Volt();
}

class MobileClassAdapter extends Socket implements MobileAdapter {

    private Volt convertVolt(Volt v, int divisor) {
        return new Volt(v.getVolts() / divisor);
    }

    public Volt get3Volt() {
        return convertVolt(getVolt(), 40);
    }

    public Volt get12Volt() {
        return convertVolt(getVolt(), 10);
    }

    public Volt get120Volt() {
        return getVolt();
    }
}

public class Q1 {
    public static void main(String[] args) {
        MobileAdapter adapter = new MobileClassAdapter();

        System.out.println("3V  = " + adapter.get3Volt().getVolts());
        System.out.println("12V = " + adapter.get12Volt().getVolts());
        System.out.println("120V = " + adapter.get120Volt().getVolts());
    }
}
