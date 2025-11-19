package org.example;
import java.util.Random;

public class MonteCarlo_Ogolny {
    public static void main(String[] args) {
        int pojemnosc = 23;
        int[] V = {6, 2, 3, 2, 3, 1};
        int[] W = {6, 4, 5, 7, 10, 2};
        int liczbaProb = 1000;
        Random losuj = new Random();

        int najlepszaWartosc = 0;
        int[] najlepszePrzedmioty = new int[pojemnosc];
        int liczbaPrzedmiotow = 0;

        for (int p = 0; p < liczbaProb; p++) {
            int pozostala = pojemnosc;
            int wartosc = 0;
            int[] plecak = new int[pojemnosc];
            int idx = 0;

            while (pozostala > 0) {
                int i = losuj.nextInt(V.length);
                if (V[i] <= pozostala) {
                    wartosc += W[i];
                    pozostala -= V[i];
                    plecak[idx++] = i;
                }
            }

            // zapisujemy najlepszą próbę
            if (wartosc > najlepszaWartosc) {
                najlepszaWartosc = wartosc;
                najlepszePrzedmioty = plecak.clone();
                liczbaPrzedmiotow = idx;
            }
        }

        System.out.println("Najlepsza wartość plecaka: " + najlepszaWartosc);
        System.out.print("Wybrane przedmioty: ");
        for (int i = 0; i < liczbaPrzedmiotow; i++) {
            System.out.print(najlepszePrzedmioty[i] + " ");
        }
        System.out.println();
    }
}
