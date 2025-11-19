package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    final static int N = 6;
    final static int V_MAX = 10;
    final static int[] V = {6,2,3,2,3,1};
    final static int[] W = {6,4,5,7,10,2};
    static int[][] WV = new int[N+1][V_MAX+1];
    public static void main(String[] args) {

        for(int i=1; i<=N; i++) {
            int wartPrzedmiotu=W[i-1];
            int objPrzedmiotu=V[i-1];

            for(int j=0; j<=V_MAX; j++){
                int nieBierzemy=WV[i-1][j];
                int bierzemy=0;
                if(objPrzedmiotu<=j){
                    bierzemy=wartPrzedmiotu+WV[i-1][j-objPrzedmiotu];
                }
                WV[i][j]=Math.max(bierzemy,nieBierzemy);


            }
        }
        for(int i=1; i<=N;i++){
            for(int j=0; j<=V_MAX; j++){
                System.out.print(WV[i][j]+"\t");

            }
            System.out.println(" ");
        }
        System.out.println(WV[N][V_MAX]);

    }
}