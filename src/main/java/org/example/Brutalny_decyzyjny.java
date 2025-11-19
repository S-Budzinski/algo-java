package org.example;

public class Brutalny_decyzyjny {
    public static void main(String[] args) {
        int[] V = {6,2,3,2,3,1};
        int[] W = {6,4,5,7,10,2};
        int maxV = 10;

        int najlepszaWartosc = 0;
        int[] najlepszy = new int[6];

        for (int a = 0; a <= 1; a++){
            for (int b=0; b<=1; b++){
                for (int c = 0; c<=1; c++){
                    for (int d = 0; d <= 1; d++){
                        for (int e = 0; e <= 1; e++){
                            for (int f = 0; f<= 1; f++){
                                int[] zestaw = {a,b,c,d,e,f};
                                int sumaV = 0;
                                int sumaW = 0;
                                for (int i = 0; i < 6; i++){

                                    if(zestaw[i] == 1){
                                        sumaW += W[i];
                                        sumaV += V[i];
                                    }
                                }

                                if (sumaV <= maxV && sumaW > najlepszaWartosc){
                                    najlepszaWartosc = sumaW;
                                    najlepszy = zestaw.clone();
                                }
                            }

                        }
                    }
                }
            }
        }
        System.out.println("Najlepsza Wartość: " + najlepszaWartosc);
        System.out.println("Przedmioty: ");
        for (int i = 0; i < 6; i++){
            if(najlepszy[i] == 1){
                System.out.println(i + " ");
            }
        }
    }
}

