package org.example;

public class Powracanie_Plecak_Ogolny {
    static int[] V = {6, 2, 3, 2, 3, 1}; // objętości
    static int[] W = {6, 4, 5, 7, 10, 2}; // wartości
    static int pojemnosc = 23;

    static int najlepszaWartosc = 0;
    static int[] najlepszePrzedmioty = new int[V.length];

    public static void main(String[] args) {
        int[] obecnePrzedmioty = new int[V.length];
        backtrack(0, 0, 0, obecnePrzedmioty);

        System.out.println("Najlepsza wartość plecaka: " + najlepszaWartosc);
        System.out.print("Wybrane przedmioty: ");
        for (int i = 0; i < V.length; i++)
            for (int j = 0; j < najlepszePrzedmioty[i]; j++)
                System.out.print(i + " ");
        System.out.println();
    }

    static void backtrack(int idx, int aktualnaObj, int aktualnaWart, int[] obecnePrzedmioty) {
        if (aktualnaObj > pojemnosc) return;
        if (aktualnaWart > najlepszaWartosc) {
            najlepszaWartosc = aktualnaWart;
            najlepszePrzedmioty = obecnePrzedmioty.clone();
        }

        if (idx == V.length) return;


        obecnePrzedmioty[idx]++;
        backtrack(idx, aktualnaObj + V[idx], aktualnaWart + W[idx], obecnePrzedmioty);
        obecnePrzedmioty[idx]--;
        backtrack(idx + 1, aktualnaObj, aktualnaWart, obecnePrzedmioty);
    }
}
