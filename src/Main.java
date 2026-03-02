public class Main {
    public static void  main(String...args) {
        Automobil a1 = new Automobil("Yugo", 50, 3);
        Automobil a2 = new Automobil("Strojadin", 40, 1);
        Motocikl m1 = new Motocikl("Yamaha", 100, "brzi");
        Motocikl m2 = new Motocikl("Kawasaki", 120, "jos brzi");

        //System.out.println(a1.prikaziPodatke() + a2.prikaziPodatke() + m1.prikaziPodatke() + m2.prikaziPodatke());
        //System.out.println(a1.prikaziPodatke());

        //a1.ubrzaj(10);

        //System.out.println(a1.prikaziPodatke());

        Vozila[] poljeVozila = new Vozila[4];
        poljeVozila[0] = a1;
        poljeVozila[1] = a2;
        poljeVozila[2] = m1;
        poljeVozila[3] = m2;

        for(Vozila i : poljeVozila) {
            i.ubrzaj(10);
            System.out.println(i.prikaziPodatke());
        }

    }
}
