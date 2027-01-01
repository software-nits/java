package com.java.practice.multithreaded;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockExample {
    static void main() {
        BankAccount account = new BankAccount();

        // if withdraw method is synchronized then second thread wait for first thread to complete
        Runnable taskWithSynchronized = () -> account.withdraw(50);

        Thread threadWithSynchronized1 = new Thread(taskWithSynchronized);
        Thread threadWithSynchronized2 = new Thread(taskWithSynchronized);

        threadWithSynchronized1.start();
        threadWithSynchronized2.start();

        SBIBankAccount sbiBankAccount = new SBIBankAccount();
        // if withdraw method is not synchronized then second thread try to get lock within specified time or else
        // go to else block and terminate.
        Runnable taskWithLock = () -> sbiBankAccount.withdraw(50);

        Thread threadWithLock1 = new Thread(taskWithLock);
        Thread threadWithLock2 = new Thread(taskWithLock);

        threadWithLock1.start();
        threadWithLock2.start();
    }

    public static class BankAccount {
        private int balance = 100;

        public synchronized void withdraw(int amount) {
            System.out.println(Thread.currentThread().getName() + " withdrawing " + amount);
            if (balance >= amount) {
                System.out.println(Thread.currentThread().getName() + " proceeding with withdrawn");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " completed withdrawal remaining balance is " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " insufficient balance");
            }
        }
    }

    public static class SBIBankAccount {
        private int balance = 100;
        private final Lock lock = new ReentrantLock();

        public void withdraw(int amount) {
            System.out.println(Thread.currentThread().getName() + " attempting to withdraw without synchronized " + amount);
            try {
                if (lock.tryLock(1000, TimeUnit.MICROSECONDS)) {
                    if (balance >= amount) {
                        System.out.println(Thread.currentThread().getName() + " proceeding with withdrawn");
                        try {
                            Thread.sleep(1000);
                            balance -= amount;
                            System.out.println(Thread.currentThread().getName() + " completed withdrawal remaining balance is " + balance);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        } finally {
                            lock.unlock();
                        }
                    } else {
                        System.out.println(Thread.currentThread().getName() + " insufficient balance");
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " could not acquire the lock, try after some time");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            if (Thread.interrupted()) {
                System.out.println(Thread.currentThread().getName() + " interrupted");
            }
        }
    }
}
