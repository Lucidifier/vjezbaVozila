public abstract class Vozila implements ubrzanje {
    private String marka;
    private double brzina;

    public Vozila(String marka, double brzina) {
        this.marka = marka;
        this.brzina = brzina;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public double getBrzina() {
        return brzina;
    }

    public void setBrzina(double brzina) {
        this.brzina = brzina;
    }

    public abstract String prikaziPodatke();

    @Override
    public double ubrzaj(double dodanaBrzina) {
        return this.brzina += dodanaBrzina;
    }
}
