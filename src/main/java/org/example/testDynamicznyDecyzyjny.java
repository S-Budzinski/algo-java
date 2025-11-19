package org.example;

public class testDynamicznyDecyzyjny {

    static int[] V = {6, 2, 3, 2, 3, 1};
    static int[] W = {6, 4, 5, 7, 10, 2};
    static int N= V.length;
    static int Vmax=10;
    static int[][] WV= new int[N+1][Vmax+1];

    public static void main(String[] args) {

        for (int i = 1; i <= N ; i++) {
            int aktObjetosc = V[i-1];
            int aktWartosc = W[i-1];

            for (int j = 0; j <= Vmax; j++) {
                int niebierzemy = WV[i-1][j];
                int bierzemy = 0;
                if (aktObjetosc<=j){
                    bierzemy = aktWartosc+WV[i-1][j-aktObjetosc];
                }
                WV[i][j]=Math.max(bierzemy,niebierzemy);

            }
        }
        for (int i = 1; i <= N; i++) {
            for (int j = 0; j <= Vmax; j++) {
                System.out.print(WV[i][j]+"\t");
            }
            System.out.println(" ");
        }
        System.out.println(WV[N][Vmax]);
    }
}
