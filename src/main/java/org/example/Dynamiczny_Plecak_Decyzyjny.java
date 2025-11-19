package org.example;

public class Dynamiczny_Plecak_Decyzyjny {
    public static void main(String[] args) {
        int[] wartosci =  {6, 4, 5, 7, 10, 2};
        int[] objetosci = {6, 2, 3, 2, 3, 1};
        int pojemnosc = 10;

        System.out.println("Maksymalna wartość plecaka: " +
                plecak(wartosci, objetosci, pojemnosc));
    }

    static int plecak(int[] W, int[] V, int P) {
        int n = W.length;
        int[][] dp = new int[n + 1][P + 1];

        for (int i = 1; i <= n; i++) {
            for (int p = 1; p <= P; p++) {

                dp[i][p] = dp[i - 1][p];

                if (V[i - 1] <= p) {
                   dp[i][p] = Math.max(dp[i][p],
                            W[i - 1] + dp[i - 1][p - V[i - 1]]);
                }
            }
        }

        System.out.print("Wybrane przedmioty: ");

        int p = P;
        for (int i = n; i > 0; i--) {
            if (dp[i][p] != dp[i - 1][p]) {      // jeśli wartość się zmieniła → przedmiot wzięty
                System.out.print((i - 1) + " "); // wypisz indeks
                p -= V[i - 1];                   // zmniejsz pojemność
            }
        }
        System.out.println();

        return dp[n][P];
    }
}
