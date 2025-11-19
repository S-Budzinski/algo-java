package org.example;

import java.util.Random;
public class Powracanie_Plecak_Decyzyjny {

    final static int N = 6;
    final static int V_MAX = 10;
    final static int[] V = {6,2,3,2,3,1};
    final static int[] W = {6,4,5,7,10,2};

    static int wartoscNaj = 0;
    static int[] wziete = new int[N];


    public static void main(String[] args) {
        int[] aktualne = new int[N];
        plecak(0,0,0, aktualne);

        System.out.println(wartoscNaj);

    }

    static void plecak(int i, int aktualnaObj, int aktualnaWar, int[] aktualne){
        if(aktualnaObj>V_MAX) return;
        if(i == N){
            if(aktualnaWar>wartoscNaj){
                wartoscNaj=aktualnaWar;
                for (int j=0; j<N; j++){
                    wziete[j]=aktualne[j];
                }
            }
            return;
        }

        aktualne[i]=0;
        plecak(i+1, aktualnaObj,aktualnaWar,aktualne);

        aktualne[i]=1;
        plecak(i+1, aktualnaObj+V[i], aktualnaWar+W[i], aktualne);

    }


}