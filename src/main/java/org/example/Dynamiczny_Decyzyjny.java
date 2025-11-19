package org.example;

public class Dynamiczny_Decyzyjny {
    final static int N = 6;
    final static int V_MAX = 10;
    final static int[] V = {6,2,3,2,3,1};
    final static int[] W = {6,4,5,7,10,2};
    static int[][] WV = new int[N+1][V_MAX+1];

    public static void main(String[] args){
       for(int i=1; i<=N;i++){
           int wartPrzedmiotu = W[i-1];
           int objPrzedmiotu = V[i-1];
           for(int j=0; j<=V_MAX; j++){
               int niebierzemy = WV[i-1][j];
               int bierzemy =0;
               if(objPrzedmiotu<=j){
                   bierzemy=wartPrzedmiotu+WV[i-1][j-objPrzedmiotu];
               }WV[i][j]=Math.max(bierzemy,niebierzemy);
           }
       }System.out.println(WV[N][V_MAX]);
    }

}
