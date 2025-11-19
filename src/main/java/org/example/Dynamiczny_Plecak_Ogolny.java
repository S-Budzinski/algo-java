package org.example;

public class Dynamiczny_Plecak_Ogolny {
    public static void main(String[] args) {
        int[] W = {6, 4, 5, 7, 10, 2};
        int[] V = {6, 2, 3, 2, 3, 1};
        int P = 23;

        int wynik = plecakNieograniczony(W, V, P);
        System.out.println("Maksymalna wartość plecaka: " + wynik);
    }

    static int plecakNieograniczony(int[] W, int[] V, int P) {
        int[] dp = new int[P + 1];
        int[] choice = new int[P + 1]; // który przedmiot wybrano jako ostatni

        for (int i = 0; i < V.length; i++) {
            for (int p = V[i]; p <= P; p++) {
                int newVal = W[i] + dp[p - V[i]];
                if (newVal > dp[p]) {
                    dp[p] = newVal;
                    choice[p] = i; // zapamiętaj przedmiot i
                }
            }
        }

        // Rekonstrukcja wyniku
        System.out.print("Wybrane przedmioty: ");
        int p = P;
        while (p > 0 && choice[p] != 0 || p == V[0]) { // gdy dp[p] może być zerowe
            int item = choice[p];
            System.out.print(item + " ");
            p -= V[item];
        }
        System.out.println();

        return dp[P];
    }
}
