package com.mmall.concurrency;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantDemoLock {

    private final ReentrantLock lock = new ReentrantLock();

    public void method1() {
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " 进入 method1");
            method2();
        } finally {
            lock.unlock();
        }
    }

    public void method2() {
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " 进入 method2");
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantDemoLock demo = new ReentrantDemoLock();
        new Thread(() -> demo.method1(), "线程B").start();
    }
}