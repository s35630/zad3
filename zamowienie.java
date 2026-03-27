import java.util.ArrayList;

public class zamowienie {
    private int numerZamowiene;
    private  klient klient;
    private ArrayList<menu> produkty;
    private boolean oplacone;
    private static int kolejnyNumer = 1;
    zamowienie(klient klient) {
        this.klient = klient;
        this.numerZamowiene = kolejnyNumer;
        kolejnyNumer++;
        this.produkty = new ArrayList<>();
        this.oplacone = false;
    }
    public void dodajProdukt(menu produkt) {
        produkty.add(produkt);
    }
    public double policzWartosc() {
        double suma = 0;

        for (menu produkt : produkty) {
            suma += produkt.getCena();
        }

        return suma;
    }
    public int policzLiczbeProduktow() {
        return produkty.size();
    }
    public void oznaczJakoOplacone() {
        oplacone = true;
    }
    public static int pobierzKolejnyNumer() {
        return kolejnyNumer;
    }
    @Override
    public String toString() {
        return "zamowienie{numerZamowienie=" + numerZamowiene +
                ", klient=" + klient.pelneDane() +
                ", liczbaProduktow=" + policzLiczbeProduktow() +
                ", wartosc=" + policzWartosc() +
                ", oplacone=" + oplacone + "}";
    }
}
