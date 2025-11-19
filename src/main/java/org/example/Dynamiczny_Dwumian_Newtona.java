package org.example;

public class Dynamiczny_Dwumian_Newtona {
    public static void printTable(int[][] table) {
        for (int i = 0; i < table.length; i++) {
            for (int j = 0; j < table[i].length; j++) {
                System.out.print(table[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int n = 5; // n jest na gorze
        int k = 5;

        int[][] C = new int[n+1][k+1];


        for (int i = 0; i <= n; i++) {
            for(int j = 0; j <= k; j++){
                if(j == i || j == 0){
                    C[i][j] = 1;
                }
            }
        }

        for (int i = 1; i <= n; i++) {
            for(int j = 1; j <= k; j++){
                if(!(j == i || j == 0)){
                    C[i][j] = C[i-1][j-1] + C[i-1][j];
                }
            }
        }
        //System.out.println(C[5][1]);
        printTable(C);
    }
}
