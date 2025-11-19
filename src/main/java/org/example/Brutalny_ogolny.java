package org.example;

public class Brutalny_ogolny {
    public static void main(String[] args) {
        int[] V = {6,2,3,2,3,1};
        int[] W = {6,4,5,7,10,2};
        int maxV = 23;

        int najlepszaWartosc = 0;
        int[] najlepszy = new int[6];

        for (int a = 0; a <= maxV / V[0]; a++){
            for (int b=0; b<= maxV / V[1]; b++){
                for (int c = 0; c<= maxV / V[2]; c++){
                    for (int d = 0; d <= maxV / V[3]; d++){
                        for (int e = 0; e <= maxV / V[4]; e++){
                            for (int f = 0; f<= maxV / V[5]; f++){
                                int[] zestaw = {a,b,c,d,e,f};
                                int sumaV = 0;
                                int sumaW = 0;

                                for (int i = 0; i < 6; i++){
                                        sumaW += zestaw[i] * W[i];
                                        sumaV += zestaw[i] * V[i];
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
            if(najlepszy[i] > 0){
                System.out.println(i + " x " + najlepszy[i]);
            }
        }
    }
}
