package org.example;

public class Zachlanne_WydawanieReszty {
    public static void main(String[] args) {
        int reszta = 18;
        int[] nominaly = {5, 2, 1};

        System.out.println("Wydawanie reszty " + reszta + " zł:");
        wydajReszte(reszta, nominaly);
    }

    static void wydajReszte(int reszta, int[] nominaly) {
        int i = 0;

        while (reszta > 0 && i < nominaly.length) {
            if (reszta >= nominaly[i]) {
                int liczbaMonet = reszta / nominaly[i];

                reszta = reszta % nominaly[i];

                System.out.println(liczbaMonet + " x " + nominaly[i] + " zł");
            }
            i++;
        }

        if (reszta > 0) {
            System.out.println("Nie można wydać pełnej reszty! Pozostało: " + reszta + " zł");
        }
    }
}
