package com.java.practice.multithreaded;

public class DeadLockCondition {
    static void main() {
        Paper paper = new Paper();
        Pen pen = new Pen();

        Thread thread1 = new Thread(new Task1(pen, paper));
        Thread thread2 = new Thread(new Task2(pen, paper));

        thread1.start();
        thread2.start();
    }
}

class Task1 implements Runnable {
    private final Pen pen;
    private final Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        paper.writeWithPenAndPaper(pen); // thread2 locks paper and tries to lock pen
    }
}

class Task2 implements Runnable {
    private final Pen pen;
    private final Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        // this is deadlock situation.
//        paper.writeWithPenAndPaper(pen); // thread1 locks pen and tries to lock paper
        // Tp prevent deadlock first lock resource which is required to run current thread.
        synchronized (paper) {
            pen.writeWithPenAndPaper(paper);
        }
    }
}

class Pen {
    public synchronized void writeWithPenAndPaper(Paper paper) {
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + " and trying to use paper " + paper);
        paper.finishWritingWithPaper();
        System.out.println(Thread.currentThread().getName() + " finished using paper " + paper);
    }

    public synchronized void finishWritingWithPen() {
        System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
    }

}

class Paper {
    public synchronized void writeWithPenAndPaper(Pen pen) {
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + " and trying to use pen " + pen);
        pen.finishWritingWithPen();
        System.out.println(Thread.currentThread().getName() + " finished using pen " + pen);
    }

    public synchronized void finishWritingWithPaper() {
        System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
    }
}
