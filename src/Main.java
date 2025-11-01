public class Main {
    public static void main(String[] args) {
        // PARTEA 1 – nave create manual
        Flota flota1 = new Flota();
        flota1.adaugaNava(new NavaCroaziera("Suceava", "RO", 1000));
        flota1.adaugaNava(new NavaCroaziera("Victoria", "RO", 5000));
        flota1.adaugaNava(new Cargou("Carpati", "RO", 10000));
        flota1.adaugaNava(new Feribot("Dunarea", "BG", 100, 20));

        System.out.println(flota1);
        flota1.utilizare();

        // PARTEA 2 – citire din fișier
        System.out.println("\n--- Flota din fișier ---");
        Flota flota2 = new Flota("flota.txt");
        System.out.println(flota2);
        flota2.utilizare();

        // PARTEA 3 – sortări
        System.out.println("\n--- Flota sortată după nume ---");
        System.out.println(flota2.toStringFlota(true));

        System.out.println("\n--- Flota sortată după pavilion ---");
        System.out.println(flota2.toStringFlota(false));
    }
}
