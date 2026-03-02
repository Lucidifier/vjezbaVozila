public class Automobil extends Vozila {
    private int brojVrata;

    public Automobil(String marka, double brzina, int brojVrata) {
        super(marka, brzina);
        this.brojVrata = brojVrata;
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) {
        this.brojVrata = brojVrata;
    }

    @Override
    public String prikaziPodatke() {
        return getMarka() + ", " + getBrzina() + ", " + getBrojVrata();
    }
}
