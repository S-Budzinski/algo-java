package org.example;

public class Brutalna_Reszta {
    static int[] limity_monet = {2, 3, 5, 20, 3, 14, 6, 9, 67};
    static int[] nominaly = {500, 200, 100, 50, 20, 10, 5, 2, 1};
    static int ile_wydac = 1241;

    public static void main(String[] args) {


        int najmniejsza_ilosc_monet = 9999999;
        int[] najlepsza_kombinacja = new int[9];

        for (int i500 = 0; i500 <= limity_monet[0]; i500++) {
            for (int i200 = 0; i200 <= limity_monet[1]; i200++) {
                for (int i100 = 0; i100 <= limity_monet[2]; i100++) {
                    for (int i50 = 0; i50 <= limity_monet[3]; i50++) {
                        for (int i20 = 0; i20 <= limity_monet[4]; i20++) {
                            for (int i10 = 0; i10 <= limity_monet[5]; i10++) {
                                for (int i5 = 0; i5 <= limity_monet[6]; i5++) {
                                    for (int i2 = 0; i2 <= limity_monet[7]; i2++) {
                                        for (int i1 = 0; i1 <= limity_monet[8]; i1++) {
                                            int suma = i500 * nominaly[0]
                                                    + i200 * nominaly[1]
                                                    + i100 * nominaly[2]
                                                    + i50 * nominaly[3]
                                                    + i20 * nominaly[4]
                                                    + i10 * nominaly[5]
                                                    + i5 * nominaly[6]
                                                    + i2 * nominaly[7]
                                                    + i1 * nominaly[8];

                                            int ile_monet = i500 + i200 + i100 + i50 + i20 + i10 + i5 + i2 + i1;
                                            int[] zestaw = {i500,i200,i100,i50,i20,i10,i5,i2,i1};
                                            if(ile_monet < najmniejsza_ilosc_monet && suma == ile_wydac){
                                                najmniejsza_ilosc_monet = ile_monet;
                                                najlepsza_kombinacja = zestaw.clone();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        System.out.println("najmniejsza_ilosc_monet: " + najmniejsza_ilosc_monet);
        System.out.println("w takiej postaci: " + najmniejsza_ilosc_monet);
        for (int i = 0; i < najlepsza_kombinacja.length; i++) {
            if (najlepsza_kombinacja[i] > 0) {
                System.out.print(najlepsza_kombinacja[i] + "x" + nominaly[i] + " ");
            }
        }
    }
}
