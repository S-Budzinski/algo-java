package org.example;

class Zachlanny_Plecak_Ogolny {

    static int V_MAX = 23;
    final static int[] V = {6,2,3,3,2,1};
    final static int[] W = {6,4,5,7,10,2};
    final static int N = 6;

    static int[] wziete = new int[N];

    public static void main(String[] args) {


        int aktWartosc = 0;
        int i=0;


        while(V_MAX>0 && i<N){//for(int i=0; Vmax>0 && i<N;i++
            if(V[i]<=V_MAX){

                while(V_MAX/V[i]>0){
                    aktWartosc += W[i];
                    V_MAX = V_MAX-V[i];
                    wziete[i]++;
                }
                i++;
            }
            else {
                i++;
            }
        }

        System.out.println("Wartosc: "+aktWartosc);

        for(int j=0; j<N; j++){
            if(wziete[j]>0){
                System.out.println("index"+j + " x " + wziete[j]);
            }
        }

    }
}