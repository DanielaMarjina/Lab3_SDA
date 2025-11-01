import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Flota {
    private Nava[] nave;
    private int nrNave;

    public Flota() {
        nave = new Nava[10];
        nrNave = 0;
    }

    public Flota(String numeFisier) {
        this();
        try (Scanner sc = new Scanner(new File(numeFisier))) {
            while (sc.hasNextLine()) {
                String linie = sc.nextLine().strip();
                if (linie.isEmpty()) continue;

                String[] parts = linie.split(",");
                for (int i = 0; i < parts.length; i++)
                    parts[i] = parts[i].strip();

                try {
                    String nume = parts[0];
                    String pavilion = parts[1];
                    String tip = parts[2];

                    Nava nava = null;

                    switch (tip) {
                        case "NavaCroaziera" -> {
                            int nrPasageri = Integer.parseInt(parts[3]);
                            if (nrPasageri > 0)
                                nava = new NavaCroaziera(nume, pavilion, nrPasageri);
                        }
                        case "Cargou" -> {
                            int capacitate = Integer.parseInt(parts[3]);
                            if (capacitate > 0)
                                nava = new Cargou(nume, pavilion, capacitate);
                        }
                        case "Feribot" -> {
                            int nrPasageri = Integer.parseInt(parts[3]);
                            int nrAuto = Integer.parseInt(parts[4]);
                            if (nrPasageri > 0 && nrAuto > 0)
                                nava = new Feribot(nume, pavilion, nrPasageri, nrAuto);
                        }
                    }

                    if (nava != null)
                        adaugaNava(nava);

                } catch (Exception ignored) {
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fisierul nu a fost gasit: " + numeFisier);
        }
    }

    public boolean adaugaNava(Nava x) {
        for (int i = 0; i < nrNave; i++) {
            if (nave[i].getNume().equals(x.getNume()) && nave[i].getPavilion().equals(x.getPavilion())) {
                System.out.println("Nava duplicată: " + x.getNume());
                return false;
            }
        }

        if (nrNave == nave.length) {
            nave = Arrays.copyOf(nave, nave.length * 2);
        }

        nave[nrNave] = x;
        nrNave++;
        return true;
    }

    public void utilizare() {
        System.out.println("Utilizare flota:");
        for (int i = 0; i < nrNave; i++) {
            System.out.print((i + 1) + ". ");
            nave[i].utilizare();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Flota:\n");
        for (int i = 0; i < nrNave; i++) {
            sb.append((i + 1)).append(". ").append(nave[i]).append("\n");
        }
        return sb.toString();
    }

    public String toStringFlota(boolean dupaNume) {
        Nava[] copie = Arrays.copyOf(nave, nrNave);
        Arrays.sort(copie, dupaNume
                ? Comparator.comparing(Nava::getNume)
                : Comparator.comparing(Nava::getPavilion));

        StringBuilder sb = new StringBuilder("Flota:\n");
        for (int i = 0; i < copie.length; i++) {
            sb.append(i + 1).append(". ").append(copie[i]).append("\n");
        }
        return sb.toString();
    }
}
