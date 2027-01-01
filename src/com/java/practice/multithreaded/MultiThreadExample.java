package com.java.practice.multithreaded;

public class MultiThreadExample {
    int counter = 1;
    static int N;
    static void main() {
        N=100;
        MultiThreadExample multiThreadExample = new MultiThreadExample();
//        Runnable evenRunnable = ()->{multiThreadExample.printEvenNumber();};
//        Thread evenThread = new Thread(evenRunnable);
//        evenThread.start();
//        Runnable oddRunnable = multiThreadExample::printOddNumber;
//        Thread oddThread = new Thread(oddRunnable);
//        oddThread.start();
        new Thread(multiThreadExample::printOddNumber).start();
        new Thread(multiThreadExample::printEvenNumber).start();
    }
    public void printEvenNumber() {
        synchronized (this) {
            while (counter < N) {
                if (counter % 2 == 1) {
                    try { wait(); }
                    catch (InterruptedException ignored) { }
                }
                System.out.print(counter++ + " ");
                notify();
            }
        }
    }
    public void printOddNumber() {
        synchronized (this) {
            while (counter < N) {
                if (counter % 2 == 0) {
                    try { wait(); }
                    catch (InterruptedException ignored) { }
                }
                System.out.print(counter++ + " ");
                notify();
            }
        }
    }
    public void printEvenNumber1() {
        synchronized (this) {
            for(int i=2;i<100;i=i+2){
                while (counter % 2 == 1) {
                    try { wait(); }
                    catch (InterruptedException ignored) { }
                }
                counter++;
                System.out.print(i + " ");
                notify();
            }
        }
    }
    public void printOddNumber1() {
        synchronized (this) {
            for(int i=1;i<100;i=i+2){
                while (counter % 2 == 0) {
                    try { wait(); }
                    catch (InterruptedException ignored) { }
                }
                counter++;
                System.out.print(i + " ");
                notify();
            }
        }
    }
}
