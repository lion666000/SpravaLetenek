public class DomaciLetenka extends Letenka {
    private int cisloTerminalu;

    public DomaciLetenka(String cisloLetenky, String odletoveMisto, String ciloveMisto, String datumOdletu, int cisloTerminalu) {
        super(cisloLetenky, odletoveMisto, ciloveMisto, datumOdletu);
        this.cisloTerminalu = cisloTerminalu;
    }

    @Override
    public String toString() {
        return super.toString() + "Číslo terminálu: " + cisloTerminalu;
    }
}
