package org.example;

public class Dziel_Zwyciezaj_Dwumian {
    static int dwumian(int n, int k) {
        if (k == 0 || k == n) return 1; // przypadki bazowe
        return dwumian(n - 1, k - 1) + dwumian(n - 1, k);
    }

    public static void main(String[] args) {
        int n = 5;
        int k = 2;
        System.out.println("C(" + n + "," + k + ") = " + dwumian(n, k));
    }
}
