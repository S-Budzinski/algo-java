package org.example;

public class Dziel_Zwyciezaj_Silnia {
    public static void main(String[] args) {
        int N = 5; // liczymy 5!
        System.out.println(N + "! = " + silnia(N));
    }

    static int silnia(int n) {
        if (n == 0 || n == 1) { // przypadek bazowy
            return 1;
        } else { // podproblem: (n-1)!
            return n * silnia(n - 1);
        }
    }
}
