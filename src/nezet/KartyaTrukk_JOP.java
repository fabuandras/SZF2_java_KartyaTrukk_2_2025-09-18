package nezet;

import javax.swing.JOptionPane;
import modell.Lap;

public class KartyaTrukk_JOP {

    // Kirakás felugró ablakban
    public void kirak(Lap[] lapok) {
        String szoveg = "1. oszlop\t2. oszlop\t3. oszlop\n\n";

        for (int sor = 0; sor < 7; sor++) {
            int idx1 = sor * 3;
            int idx2 = sor * 3 + 1;
            int idx3 = sor * 3 + 2;

            szoveg += lapok[idx1].toString() + "\t"
                    + lapok[idx2].toString() + "\t"
                    + lapok[idx3].toString() + "\n";
        }

        JOptionPane.showMessageDialog(null, szoveg, "Pakli kirakása", JOptionPane.INFORMATION_MESSAGE);
    }

    // Oszlopválasztás a lapok megjelenítése után
    public int melyik(Lap[] lapok) {
        // Először kirakjuk a lapokat a kérdés fölé
        String szoveg = "1. oszlop\t2. oszlop\t3. oszlop\n\n";
        for (int sor = 0; sor < 7; sor++) {
            int idx1 = sor * 3;
            int idx2 = sor * 3 + 1;
            int idx3 = sor * 3 + 2;

            szoveg += lapok[idx1].toString() + "\t"
                    + lapok[idx2].toString() + "\t"
                    + lapok[idx3].toString() + "\n";
        }

        int oszlop = 0;
        while (oszlop < 1 || oszlop > 3) {
            String input = JOptionPane.showInputDialog(
                    null,
                    szoveg + "\nMelyik oszlopban van a kiválasztott lap? (1-3)",
                    "Kártyatrükk - Oszlop választás",
                    JOptionPane.QUESTION_MESSAGE);

            if (input == null) { // Cancel gomb
                System.exit(0);
            }

            try {
                oszlop = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Hibás bevitel! Kérlek, 1-3 számot írj be.", "Hiba", JOptionPane.ERROR_MESSAGE);
            }
        }

        return oszlop;
    }

    // Végső lap megjelenítése
    public void mutatVegsoLap(Lap lap) {
        JOptionPane.showMessageDialog(null, "A gondolt lapod: " + lap.toString(), "Eredmény", JOptionPane.INFORMATION_MESSAGE);
    }
}
