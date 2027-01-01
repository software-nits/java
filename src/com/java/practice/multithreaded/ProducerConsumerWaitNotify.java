package com.java.practice.multithreaded;

import java.util.LinkedList;

/**
 * Simple Producer-Consumer example using wait() and notifyAll().
 * - BoundedBuffer uses synchronized, wait and notifyAll to coordinate producers and consumers.
 * - Producers call put(), consumers call take(). Both use while loops to handle spurious wake-ups.
 * <p>
 * To run (from project root):
 *   mkdir out; javac -d out src\com\java\practice\multithreaded\ProducerConsumerWaitNotify.java; java -cp out com.java.practice.multithreaded.ProducerConsumerWaitNotify
 */
public class ProducerConsumerWaitNotify {

    static class BoundedBuffer<T> {
        private final LinkedList<T> buffer = new LinkedList<>();
        private final int capacity;

        public BoundedBuffer(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
            this.capacity = capacity;
        }

        public synchronized void put(T item) throws InterruptedException {
            while (buffer.size() == capacity) {
                // buffer full -> wait until a consumer takes an item
                wait();
            }
            buffer.addLast(item);
            // notify waiting consumers that an item is available
            notifyAll();
        }

        public synchronized T take() throws InterruptedException {
            while (buffer.isEmpty()) {
                // buffer empty -> wait until a producer puts an item
                wait();
            }
            T item = buffer.removeFirst();
            // notify waiting producers that space is available
            notifyAll();
            return item;
        }

        public synchronized int size() {
            return buffer.size();
        }
    }

    static class Producer implements Runnable {
        private final BoundedBuffer<Integer> buffer;
        private final int startValue;
        private final long delayMs;

        public Producer(BoundedBuffer<Integer> buffer, int startValue, long delayMs) {
            this.buffer = buffer;
            this.startValue = startValue;
            this.delayMs = delayMs;
        }

        @Override
        public void run() {
            int value = startValue;
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    buffer.put(value);
                    System.out.printf("%s produced: %d (buffer=%d)\n", Thread.currentThread().getName(), value, buffer.size());
                    value++;
                    Thread.sleep(delayMs);
                }
            } catch (InterruptedException e) {
                // Respect interruption: exit gracefully
                Thread.currentThread().interrupt();
            }
            System.out.printf("%s exiting\n", Thread.currentThread().getName());
        }
    }

    static class Consumer implements Runnable {
        private final BoundedBuffer<Integer> buffer;
        private final long delayMs;

        public Consumer(BoundedBuffer<Integer> buffer, long delayMs) {
            this.buffer = buffer;
            this.delayMs = delayMs;
        }

        @Override
        public void run() {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    Integer item = buffer.take();
                    System.out.printf("%s consumed: %d (buffer=%d)\n", Thread.currentThread().getName(), item, buffer.size());
                    Thread.sleep(delayMs);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.printf("%s exiting\n", Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(5);

        Thread producer1 = new Thread(new Producer(buffer, 1, 100), "Producer-1");
        Thread producer2 = new Thread(new Producer(buffer, 1000, 150), "Producer-2");
        Thread consumer1 = new Thread(new Consumer(buffer, 200), "Consumer-1");
        Thread consumer2 = new Thread(new Consumer(buffer, 300), "Consumer-2");

        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();

        // Let them run for some time
        Thread.sleep(5000);

        // Request shutdown
        System.out.println("Requesting shutdown...");
        producer1.interrupt();
        producer2.interrupt();
        consumer1.interrupt();
        consumer2.interrupt();

        // Wake up any threads waiting on the buffer so they can exit promptly
        synchronized (buffer) {
            buffer.notifyAll();
        }

        // Wait for threads to finish
        producer1.join();
        producer2.join();
        consumer1.join();
        consumer2.join();

        System.out.println("All threads stopped. Final buffer size: " + buffer.size());
    }
}

