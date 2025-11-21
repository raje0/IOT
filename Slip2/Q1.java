// Q.1 Write a Java Program to implement Singleton pattern for multithreading 

import java.io.*;

class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

class MyThread extends Thread {
    public void run() {
        Singleton obj = Singleton.getInstance();
        System.out.println("Instance: " + obj);
    }
}

public class Q1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.start();
        t2.start();
        t3.start();
    }
}
































































