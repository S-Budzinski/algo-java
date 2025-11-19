package org.example;

public class Dynamiczny_Fibo {
    static int ilosc_dodawan = 0;

    public static void main(String[] args){
        int N = 5;
        int[] lista = new int[N];
        lista[0] = 1;
        lista[1] = 1;

        for(int i=2; i<=N; i++){
            lista[i] = lista[i-1] + lista[i-2];
            ilosc_dodawan++;
        }
        System.out.println("Szukany wyraz: " + lista[N]);
        System.out.println("Ilosc dodawan: " + ilosc_dodawan);
    }
}
