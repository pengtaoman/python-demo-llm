package com.mmall.concurrency;

import java.util.concurrent.atomic.AtomicReference;

class SpinLock {
    private final AtomicReference<Thread> owner = new AtomicReference<>();

    public void lock() {
        Thread current = Thread.currentThread();
        while (!owner.compareAndSet(null, current)) {
            // 自旋等待锁释放（忙等）
        }
    }

    public void unlock() {
        Thread current = Thread.currentThread();
        owner.compareAndSet(current, null);
    }
}

public class SpinLockDemo {
    private static int count = 0;
    private static final SpinLock lock = new SpinLock();

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100000; j++) {
                    //lock.lock();
                    try {
                        System.out.println(Thread.currentThread().getName());
                        count++; // 临界区
                    } finally {
                        //lock.unlock();
                    }
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("最终结果: " + count);
    }
}
