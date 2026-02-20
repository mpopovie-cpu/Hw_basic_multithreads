package ru.otus.java.basic;

public class ArrySingleThread {

    public static void main(String[] args) {

        int sze = 100_000_000;
        double[] arr = new double[sze];

        long strt = System.currentTimeMillis();

        for (int i = 0; i < sze; i++) {
            arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }

        long nd = System.currentTimeMillis();

        System.out.println("Time with single thred: " + (nd - strt) + " ms");
    }
}