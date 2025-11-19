package org.example;

public class Dziel_Zwyciezaj_Ogolny {

    final static int POJEMNOSC = 23;
    final static int[] V = {6, 2, 3, 2, 3, 1};
    final static int[] W = {6, 4, 5, 7, 10, 2};

    static int[] plecak(int v) {
        int[] najlepszy = new int[7]; // wszystko domyślnie = 0

        if (v == 0) return najlepszy;

        for (int i = 0; i < 6; i++) {
            if (V[i] <= v) {
                int[] wynik = plecak(v - V[i]);

                int nowaWartosc = wynik[0] + W[i];

                if (nowaWartosc > najlepszy[0]) {
                    najlepszy = wynik.clone();
                    najlepszy[0] = nowaWartosc;
                    najlepszy[i+1]++;
                }
            }
        }

        return najlepszy;
    }

    public static void main(String[] args) {
        int[] wynik = plecak(POJEMNOSC);

        System.out.println("Maksymalna wartość: " + wynik[0]);
        for (int i = 0; i < 6; i++) {
            System.out.println("Przedmiot " + i + ": " + wynik[i + 1]);
        }
    }
}
