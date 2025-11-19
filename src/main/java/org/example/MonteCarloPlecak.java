package org.example;

import java.util.Random;

public class MonteCarloPlecak {
    static int[] V = {6, 2, 3, 2, 3, 1};
    static int[] W = {6, 4, 5, 7, 10, 2};
    static int Vmax=10;
    static int Iteracje=10000;
    static int Wmax=0;
    static int N=V.length;
    static int[] NajZestaw= new int[N];


    public static void main(String[] args) {
        Random losuj = new Random();

        for(int i=0; i<Iteracje;i++){
            int aktW=0;
            int aktV=0;
            int []aktZestaw = new int[N];

            for(int j=0;j<N;j++){
                if(losuj.nextBoolean()){
                    int maxSztuk = (Vmax-aktV)/V[j];
                    if(maxSztuk>0) {
                        aktV += maxSztuk*V[j];
                        aktW += maxSztuk*W[j];
                        aktZestaw[j] = maxSztuk;
                    }
                }
            }

            if(aktV<=Vmax && aktW>Wmax){
                Wmax=aktW;
                NajZestaw=aktZestaw.clone();
            }

        }
        for(int j=0; j<N;j++){
            System.out.println(NajZestaw[j]+" ");
        }

    }
}