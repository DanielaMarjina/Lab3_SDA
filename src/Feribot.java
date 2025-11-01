public class Feribot extends NavaCroaziera {
    private int nrAuto;

    public Feribot(String nume, String pavilion, int nrPasageri, int nrAuto) {
        super(nume, pavilion, nrPasageri);
        if (nrAuto <= 0)
            throw new IllegalArgumentException("Numărul de autovehicule trebuie să fie pozitiv!");
        this.nrAuto = nrAuto;
    }

    @Override
    public void utilizare() {
        System.out.println(getNume() + " - Transport vehicule și pasageri");
    }

    @Override
    public String toString() {
        return "Feribot - " + super.toString().replace("NavaCroaziera - ", "") + ", nrAuto=" + nrAuto;
    }
}
