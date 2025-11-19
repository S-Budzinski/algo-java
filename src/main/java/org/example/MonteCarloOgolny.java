package org.example;
import java.util.Random;

public class MonteCarloOgolny {

    static int[] V = {6, 2, 3, 2, 3, 1};
    static int[] W = {6, 4, 5, 7, 10, 2};
    static int Iteracje = 100;
    static int Vmax = 10;
    static int N = V.length;
    static int Wmax=0;
    static int[] najZestaw=new int[N];

    public static void main(String[] args) {
        Random losuj = new Random();

        for(int i=0; i<Iteracje; i++){
            int[] aktZestaw = new int[N];
            int aktW = 0;
            int aktV = 0;

            for(int j=0; j<N; j++){
                if(losuj.nextBoolean()){
                    // DODANE: Obliczenie maksymalnej liczby sztuk które się zmieszczą
                    int maxSztuk = (Vmax - aktV) / V[j];
                    if (maxSztuk > 0) {
                        aktW += maxSztuk * W[j];
                        aktV += maxSztuk * V[j];
                        aktZestaw[j] = maxSztuk;
                    }
                }
            }

            if (aktV <= Vmax && aktW > Wmax){
                Wmax = aktW;
                najZestaw = aktZestaw.clone();
            }
        }

        System.out.println("Najlepszy zestaw:");
        for(int i=0; i<N; i++){
            System.out.println("Przedmiot " + i + ": " + najZestaw[i] + " sztuk");
        }
        System.out.println("Wartość: " + Wmax);
    }
}