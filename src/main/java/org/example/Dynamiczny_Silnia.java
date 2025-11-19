package org.example;

public class Dynamiczny_Silnia {
    public static void main(String[] args) {
        int N = 5; // liczymy 5!
        System.out.println(N + "! = " + silnia(N));
    }

    static int silnia(int n) {
        if (n == 0 || n == 1) return 1;

        int[] tab = new int[n + 1]; // tablica do przechowywania wyników
        tab[0] = 1;
        tab[1] = 1;

        for (int i = 2; i <= n; i++) {
            tab[i] = i * tab[i - 1];
        }

        return tab[n];
    }
}
