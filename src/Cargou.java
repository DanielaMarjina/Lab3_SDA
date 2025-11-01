public class Cargou extends Nava {
    private int capacitateIncarcare;

    public Cargou(String nume, String pavilion, int capacitateIncarcare) {
        super(nume, pavilion);
        if (capacitateIncarcare <= 0)
            throw new IllegalArgumentException("Capacitatea trebuie să fie pozitivă!");
        this.capacitateIncarcare = capacitateIncarcare;
    }

    @Override
    public void utilizare() {
        System.out.println(getNume() + " - Transport marfuri");
    }

    @Override
    public String toString() {
        return "Cargou - " + super.toString() + ", capacitateIncarcare=" + capacitateIncarcare;
    }
}
