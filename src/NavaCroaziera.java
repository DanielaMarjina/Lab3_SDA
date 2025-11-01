public class NavaCroaziera extends Nava {
    private int nrPasageri;

    public NavaCroaziera(String nume, String pavilion, int nrPasageri) {
        super(nume, pavilion);
        if (nrPasageri <= 0)
            throw new IllegalArgumentException("Numărul de pasageri trebuie să fie pozitiv!");
        this.nrPasageri = nrPasageri;
    }

    @Override
    public void utilizare() {
        System.out.println(getNume() + " - Croaziere de lux");
    }

    @Override
    public String toString() {
        return "NavaCroaziera - " + super.toString() + ", nrPasageri=" + nrPasageri;
    }
}
