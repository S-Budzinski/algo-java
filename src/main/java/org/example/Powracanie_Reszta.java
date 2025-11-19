package org.example;

public class Powracanie_Reszta {
    static int[] MONETY = {5, 2, 1};
    static int minLiczbaMonet = Integer.MAX_VALUE;
    static int[] najlepszeMonety;

    public static void main(String[] args) {
        int reszta = 18;
        najlepszeMonety = new int[reszta];
        backtrack(reszta, 0, 0, new int[reszta]);

        if (minLiczbaMonet < Integer.MAX_VALUE) {
            System.out.print("Minimalna liczba monet: " + minLiczbaMonet + "\nMonety: ");
            for (int i = 0; i < minLiczbaMonet; i++) System.out.print(najlepszeMonety[i] + " ");
        } else {
            System.out.println("Nie można wydać reszty.");
        }
    }

    static void backtrack(int resztaPozostala, int idxMonety, int liczbaMonet, int[] obecneMonety) {
        if (resztaPozostala == 0) {
            if (liczbaMonet < minLiczbaMonet) {
                minLiczbaMonet = liczbaMonet;
                najlepszeMonety = obecneMonety.clone();
            }
            return;
        }
        if (idxMonety >= MONETY.length || liczbaMonet >= minLiczbaMonet || resztaPozostala < 0)
            return;

        // użycie obecnej monety
        obecneMonety[liczbaMonet] = MONETY[idxMonety];
        backtrack(resztaPozostala - MONETY[idxMonety], idxMonety, liczbaMonet + 1, obecneMonety);

        // przejście do następnej monety
        backtrack(resztaPozostala, idxMonety + 1, liczbaMonet, obecneMonety);
    }
}
