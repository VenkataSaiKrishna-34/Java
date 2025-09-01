package org.example.Concurrency_1.NumberPrinter;

public class Main {
    public static void main(String[] args) {
        for(int i=0;i<100;i++){
            Thread thread = new Thread(new NumberPrinter(i));
            thread.setName("MyThread-" + i);
            thread.start();
        }
    }
}