public class main {
    public static void main(String[] args) {
        menu p1 = new menu("A-11", "Cola", 10.0, "napoj");
        menu p2 = new menu("A-12", "Piwo", 12.0, "napoj");
        menu p3 = new menu("A-13", "Tort", 30.5, "desert");

        klient k1 = new klient(1, "Jan", "Kowalski", "jan@mail.com");

        zamowienie z1 = new zamowienie(k1);
        z1.dodajProdukt(p1);
        z1.dodajProdukt(p2);
        z1.dodajProdukt(p3);

        System.out.println(k1);
        System.out.println(z1);
        System.out.println("Laczna wartosc: " + z1.policzWartosc());
        System.out.println("Liczba produktow: " + z1.policzLiczbeProduktow());
        System.out.println("Liczba produktow w systemie: " + menu.getLiczbaProduktow());

        menu kopia = new menu("A-11", "Cola2", 10.0, "napoj");
        System.out.println("Czy produkty sa rowne? " + p1.equals(kopia));

        z1.oznaczJakoOplacone();
        System.out.println(z1);
    }
}