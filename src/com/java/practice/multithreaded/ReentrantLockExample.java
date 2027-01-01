package com.java.practice.multithreaded;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private final Lock lock = new ReentrantLock();

    static void main() {
        ReentrantLockExample example = new ReentrantLockExample();
        example.outerMethod();
    }

    private void outerMethod() {
        lock.lock();
        try {
            System.out.println("outer method");
            innerMethod();
        } finally {
            lock.unlock();
        }
    }

    private void innerMethod() {
        lock.lock();
        try {
            System.out.println("inner method");
        } finally {
            lock.unlock();
        }
    }
}
