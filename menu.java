public class menu {
    private String kode;
    private String nazwa;
    private double cena;
    private String kategoria;
    private static int liczbaProduktow = 0;
    menu(String kode, String nazwa, double cena, String kategoria) {
        this.kode = kode;
        this.nazwa = nazwa;
        this.cena = cena;
        this.kategoria = kategoria;
        liczbaProduktow++;
    }
    public static int getLiczbaProduktow() {
        return liczbaProduktow;
    }
        public String getKod() {
            return kode;
        }

        public String getNazwa() {
            return nazwa;
        }

        public double getCena() {
            return cena;
        }

        public String getKategoria() {
            return kategoria;
        }
    @Override
    public String toString() {
        return "menu{kod='" + kode + "', nazwa='" + nazwa + "', cena=" + cena + ", kategoria='" + kategoria + "'}";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        menu other = (menu) obj;
        return this.kode.equals(other.kode);
    }
    }
