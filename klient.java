public class klient {
    private int idKlienta;
    private String imie;
    private String nazwisko;
    private String email;

    klient(int idKlienta, String imie, String nazwisko, String email) {
        this.idKlienta = idKlienta;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
    }

    public String pelneDane() {
        return imie + " " + nazwisko + " " + email;
    }

    @Override
    public String toString() {
        return "klient{idKlienta=" + idKlienta + ", imie='" + imie + "', nazwisko='" + nazwisko + "', email='" + email + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        klient other = (klient) obj;
        return this.idKlienta == other.idKlienta;

    }
}
