package main;

import modell.Pakli;
import modell.Lap;
import nezet.KartyaTrukk_JOP;

public class Indit {

    public static void main(String[] args) {
        Indit indit = new Indit();
        indit.indito();
    }

    private void indito() {
        Pakli pakli = new Pakli();
        KartyaTrukk_JOP kartyaTrukk = new KartyaTrukk_JOP();

        for (int i = 0; i < 3; i++) {
            // A lapok felugró ablakban történő kirakása
            // kartyaTrukk.kirak(pakli.getLapok());  // Ezt külön már nem kell, mert a melyik() is kirakja
            int oszlop = kartyaTrukk.melyik(pakli.getLapok()); // <-- itt adjuk át a lapokat
            pakli.kever(oszlop);
        }

        // A végső lap megjelenítése
        kartyaTrukk.mutatVegsoLap(pakli.getLapok()[10]);
    }
}
