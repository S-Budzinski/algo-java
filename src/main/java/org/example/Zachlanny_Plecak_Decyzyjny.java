package org.example;

public class Zachlanny_Plecak_Decyzyjny {
    public static void main(String[] args) {
        int pojemnosc = 10;
        int[] V = {6, 2, 3, 2, 3, 1};
        int[] W = {6, 4, 5, 7, 10, 2};

        int sumaWartosci = 0;
        System.out.println("Pakowanie plecaka o pojemności " + pojemnosc + ":");

        while (pojemnosc > 0) {
            int best = -1;
            double bestRatio = 0;

            for (int i = 0; i < V.length; i++) {
                if (V[i] > 0 && (double) W[i] / V[i] > bestRatio && V[i] <= pojemnosc) {
                    best = i;
                    bestRatio = (double) W[i] / V[i];
                }
            }

            if (best == -1) break;

            System.out.println("Wybrano przedmiot " + best);
            sumaWartosci += W[best];
            pojemnosc -= V[best];

            V[best] = 0;
        }

        System.out.println("Suma wartości w plecaku: " + sumaWartosci);
    }
}
