package org.example;

public class Brutalny_TrojkiPitagorejskie {
    public static void main(String[] args) {
        for (int x = 20; x >= 1; x--) {
            for (int y = 20; y >= 1; y--) {
                for (int z = 20; z >= 1; z--) {
                    if (x*x + y*y == z*z) {
                        System.out.println(x + " " + y + " " + z);
                        return;
                    }
                }
            }
        }
    }
}
