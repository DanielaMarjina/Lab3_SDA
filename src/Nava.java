public abstract class Nava {
    private String nume;
    private String pavilion;

    public Nava(String nume, String pavilion) {
        this.nume = nume;
        this.pavilion = pavilion;
    }

    public String getNume() {
        return nume;
    }

    public String getPavilion() {
        return pavilion;
    }

    @Override
    public String toString() {
        return "nume='" + nume + "', pavilion='" + pavilion + "'";
    }

    public abstract void utilizare();
}
