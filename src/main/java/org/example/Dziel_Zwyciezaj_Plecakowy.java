package org.example;

public class Dziel_Zwyciezaj_Plecakowy {
    final static int POJEMNOSC = 10;
    final static int[] V = {6, 2, 3, 2, 3, 1};
    final static int[] W = {6, 4, 5, 7, 10, 2};
    final static int N = V.length;

    // Funkcja rekurencyjna: maksymalna wartość plecaka dla przedmiotów 0..i i pojemności v
    static int plecak(int i, int v) {
        if (v == 0 || i < 0) return 0; // przypadki bazowe
        if (V[i] > v) return plecak(i - 1, v); // i-ty przedmiot się nie mieści
        // bierzemy albo nie bierzemy i-tego przedmiotu
        int bezPrzedmiotu = plecak(i - 1, v);
        int zPrzedmiotem = W[i] + plecak(i - 1, v - V[i]);
        return Math.max(bezPrzedmiotu, zPrzedmiotem);
    }

    public static void main(String[] args) {
        int maksWartosc = plecak(N - 1, POJEMNOSC);
        System.out.println("Maksymalna wartość plecaka: " + maksWartosc);

        int v = POJEMNOSC;
        System.out.print("Wybrane przedmioty: ");
        for (int i = N - 1; i >= 0; i--) {
            if (i == 0) {
                if (v >= V[i] && plecak(i, v) == W[i]) System.out.print(i + " ");
            } else if (plecak(i, v) != plecak(i - 1, v)) {
                System.out.print(i + " ");
                v -= V[i];
            }
        }
        System.out.println();
    }
}
