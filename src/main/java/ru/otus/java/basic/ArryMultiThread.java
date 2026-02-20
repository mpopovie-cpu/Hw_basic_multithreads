package ru.otus.java.basic;

public class ArryMultiThread {

    public static void main(String[] args) throws InterruptedException {

        int sze = 100_000_000;
        double[] arr = new double[sze];

        long strt = System.currentTimeMillis();

        Thread t1 = new Thread(() -> fillPrt(arr, 0, sze / 4));
        Thread t2 = new Thread(() -> fillPrt(arr, sze / 4, sze / 2));
        Thread t3 = new Thread(() -> fillPrt(arr, sze / 2, 3 * sze / 4));
        Thread t4 = new Thread(() -> fillPrt(arr, 3 * sze / 4, sze));

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        long nd = System.currentTimeMillis();

        System.out.println("Time with 4 threds: " + (nd - strt) + " ms");
    }

    private static void fillPrt(double[] arr, int strt, int nd) {
        for (int i = strt; i < nd; i++) {
            arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }
    }
}
