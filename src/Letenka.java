public class Letenka {
    private String cisloLetenky;
    private String odletoveMisto;
    private String ciloveMisto;
    private String datumOdletu; // ve formátu dd.MM.yyyy

    public Letenka(String cisloLetenky, String odletoveMisto, String ciloveMisto, String datumOdletu) {
        this.cisloLetenky = cisloLetenky;
        this.odletoveMisto = odletoveMisto;
        this.ciloveMisto = ciloveMisto;
        this.datumOdletu = datumOdletu;
    }

    public String getCisloLetenky() {
        return cisloLetenky;
    }

    public String getDatumOdletu() {
        return datumOdletu;
    }

    @Override
    public String toString() {
        return "Číslo letenky: " + cisloLetenky + " Místo odletu: " + odletoveMisto + " Cílové místo: " + ciloveMisto + " Datum odletu: " + datumOdletu;
    }
}
