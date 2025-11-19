package org.example;

public class pakujCenne {

    static final int[] V = {6, 2, 3, 3, 1, 2};
    static final int[] W = {6, 4, 5, 10, 2, 7};
    static final int N = 6;
    static final int MAKS_V = 10;


    public static void pakujCenne() {
        boolean[] chosen = new boolean[N];
        int currentV = 0;
        int step = 0;

        while (step < N) {
            int najlepsza_wartosc = -1;
            int miejsce = -1;
            for (int i = 0; i < N; i++) {
                if (!chosen[i] && W[i] > najlepsza_wartosc && currentV + V[i] <= MAKS_V) {
                    najlepsza_wartosc = W[i];
                    miejsce = i;
                }
            }

            if (miejsce != -1) {
                chosen[miejsce] = true;
                currentV += V[miejsce];
            }
            step++;
        }

        int suma = 0;
        System.out.print("pakujCenne: ");
        for (int i = 0; i < N; i++) {
            if (chosen[i]) {
                System.out.print(i + " ");
                suma += W[i];
            }
        }
        System.out.println("\nWartość zestawu: " + suma + "\n");
    }

    public static void pakujMale() {
        boolean[] chosen = new boolean[N];
        int currentV = 0;
        int step = 0;

        while (step < N) {
            int najmniejszeV = V[0];
            int miejsce = -1;

            for (int i = 1; i < N; i++) {
                if (!chosen[i] && V[i] < najmniejszeV && currentV + V[i] <= MAKS_V) {
                    najmniejszeV = V[i];
                    miejsce = i;
                }
            }

            if (miejsce != -1) {
                chosen[miejsce] = true;
                currentV += V[miejsce];
            }
            step++;
        }

        int suma = 0;
        System.out.print("pakujMale: ");
        for (int i = 0; i < N; i++) {
            if (chosen[i]) {
                System.out.print(i + " ");
                suma += W[i];
            }
        }
        System.out.println("\nWartość zestawu: " + suma + "\n");
    }

    public static void pakujOptymalne() {
        float[] pomoc = new float[N];
        boolean[] chosen = new boolean[N];

        for (int i = 0; i < N; i++) {
            pomoc[i] = (float) W[i] / (float) V[i];
        }

        int currentV = 0;
        int steps = 0;

        while (steps < N) {
            float najWynik = pomoc[0];
            int miejsce = 0;
            for (int i = 0; i < N; i++) {
                if (pomoc[i] > najWynik && !chosen[i]) {
                    najWynik = pomoc[i];
                    miejsce = i;
                }
            }
            steps++;
            if (currentV + V[miejsce] <= MAKS_V) {
                chosen[miejsce] = true;


            }
        }
    }
}