// Q.1 Write a Java Program to implement Adapter pattern for Enumeration iterator
import java.util.*;

class EnumIteratorAdapter implements Iterator<Object> {
    private Enumeration<?> enumeration;

    public EnumIteratorAdapter(Enumeration<?> enumeration) {
        this.enumeration = enumeration;
    }

    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    public Object next() {
        return enumeration.nextElement();
    }

    public void remove() {}
}

public class Q1 {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();
        v.add("Apple");
        v.add("Banana");
        v.add("Cherry");

        Enumeration<String> e = v.elements();
        Iterator<Object> it = new EnumIteratorAdapter(e);

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
