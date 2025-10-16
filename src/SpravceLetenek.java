import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class SpravceLetenek {
    private ArrayList<Letenka> seznamLetenek = new ArrayList<>();

    public void pridatLetenku(Letenka letenka) {
        seznamLetenek.add(letenka);
    }

    public void odebratLetenku(String cisloLetenky) {
        Letenka l = najitLetenkuPodleCisla(cisloLetenky);
        if (l != null) {
            seznamLetenek.remove(l);
            System.out.println("Letenka byla odstraněna.");
        } else {
            System.out.println("Letenka s tímto číslem nebyla nalezena.");
        }
    }

    public void vypsatLetenky() {
        if (seznamLetenek.isEmpty()) {
            System.out.println("Žádné letenky nejsou uloženy.");
        } else {
            for (Letenka l : seznamLetenek) {
                System.out.println(l);
            }
        }
    }

    public Letenka najitLetenkuPodleCisla(String cisloLetenky) {
        for (Letenka l : seznamLetenek) {
            if (l.getCisloLetenky().equalsIgnoreCase(cisloLetenky)) {
                return l;
            }
        }
        return null;
    }

    public void vypsatLetenkyZeme(String zeme) {
        boolean nalezeno = false;
        for (Letenka l : seznamLetenek) {
            if (l instanceof MezinarodniLetenka) {
                MezinarodniLetenka m = (MezinarodniLetenka) l;
                if (m.getZemePristani().equalsIgnoreCase(zeme)) {
                    System.out.println(m);
                    nalezeno = true;
                }
            }
        }
        if (!nalezeno) {
            System.out.println("Nebyly nalezeny žádné letenky do této země.");
        }
    }

    public void odstranitProbehleLetenky() {
        Date dnes = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        seznamLetenek.removeIf(l -> {
            try {
                Date datumLetu = sdf.parse(l.getDatumOdletu());
                return datumLetu.before(dnes);
            } catch (ParseException e) {
                return false;
            }
        });
        System.out.println("Byly odstraněny všechny proběhlé lety.");
    }
}
