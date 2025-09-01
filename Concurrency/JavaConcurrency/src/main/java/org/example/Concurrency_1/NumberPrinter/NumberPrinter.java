package org.example.Concurrency_1.NumberPrinter;

public class NumberPrinter implements Runnable{
    int number;
    public NumberPrinter(int number){
        this.number = number;
    }

    @Override
    public void run(){
        System.out.println("Printing " + number + " from " + Thread.currentThread().getName());
    }
}
