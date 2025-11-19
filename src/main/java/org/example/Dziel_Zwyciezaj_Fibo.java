package org.example;

public class Dziel_Zwyciezaj_Fibo {
    public static void main(String[] args) {
        int n = 6;
        int wynik = fibo(n);
        System.out.println("Fibo(" + n + ") = " + wynik);
    }

    static int fibo(int n) {
        if (n == 1 || n == 2) {
            return 1;
        } else {
            return fibo(n - 1) + fibo(n - 2);
        }
    }
}
