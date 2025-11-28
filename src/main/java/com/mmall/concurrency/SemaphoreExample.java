package com.mmall.concurrency;

import java.util.concurrent.Semaphore;

public class SemaphoreExample {
    private static final Semaphore semaphore = new Semaphore(3); // 最多 3 个线程同时访问

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            new Thread(() -> {
                try {
                    semaphore.acquire(); // 获取许可
                    System.out.println(Thread.currentThread().getName() + " 开始访问资源");
                    Thread.sleep(1000); // 模拟访问资源
                    System.out.println(Thread.currentThread().getName() + " 访问结束");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    semaphore.release(); // 释放许可
                }
            }, "线程-" + i).start();
        }
    }
}
