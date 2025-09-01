package org.example.Concurrency_1.Factorial;

import java.math.BigInteger;
import java.util.BitSet;

public class FactorialThread extends Thread{
    private long number;
    private BigInteger result;
    private boolean isFinished;

    FactorialThread(long number){
        this.number = number;
        this.result = BigInteger.valueOf(0); //Or BigInteger.ZERO;
        this.isFinished = false;
    }

    public void run(){
        result = getFactorial(number);
        isFinished = true;
    }

    BigInteger getFactorial(long number){
        BigInteger ans = BigInteger.ONE;
        for(long i=2;i<=number;i++){
            ans = ans.multiply(BigInteger.valueOf(i));
        }
        return ans;
    }

    BigInteger getResult(){
        return result;
    }

    boolean isFinished(){
        return isFinished;
    }
}
