import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SpravceLetenek spravce = new SpravceLetenek();
        int volba;

        do {
            System.out.println("\n=== SPRÁVA LETENEK ===");
            System.out.println("1. Přidat domácí letenku");
            System.out.println("2. Přidat mezinárodní letenku");
            System.out.println("3. Vypsat všechny letenky");
            System.out.println("4. Najít letenku podle čísla");
            System.out.println("5. Vypsat letenky podle země");
            System.out.println("6. Odebrat letenku podle čísla");
            System.out.println("7. Odstranit proběhlé letenky");
            System.out.println("0. Konec");
            System.out.print("Zadejte volbu: ");
            volba = Integer.parseInt(sc.nextLine());

            switch (volba) {
                case 1 -> {
                    System.out.print("Číslo letenky: ");
                    String cislo = sc.nextLine();
                    System.out.print("Odletové místo: ");
                    String odlet = sc.nextLine();
                    System.out.print("Cílové místo: ");
                    String cil = sc.nextLine();
                    System.out.print("Datum odletu (dd.MM.yyyy): ");
                    String datum = sc.nextLine();
                    System.out.print("Číslo terminálu: ");
                    int terminal = Integer.parseInt(sc.nextLine());

                    spravce.pridatLetenku(new DomaciLetenka(cislo, odlet, cil, datum, terminal));
                }

                case 2 -> {
                    System.out.print("Číslo letenky: ");
                    String cislo = sc.nextLine();
                    System.out.print("Odletové místo: ");
                    String odlet = sc.nextLine();
                    System.out.print("Cílové místo: ");
                    String cil = sc.nextLine();
                    System.out.print("Datum odletu (dd.MM.yyyy): ");
                    String datum = sc.nextLine();
                    System.out.print("Země přistání: ");
                    String zeme = sc.nextLine();

                    spravce.pridatLetenku(new MezinarodniLetenka(cislo, odlet, cil, datum, zeme));
                }

                case 3 -> spravce.vypsatLetenky();

                case 4 -> {
                    System.out.print("Zadejte číslo letenky: ");
                    String cislo = sc.nextLine();
                    Letenka l = spravce.najitLetenkuPodleCisla(cislo);
                    if (l != null)
                        System.out.println(l);
                    else
                        System.out.println("Letenka nebyla nalezena.");
                }

                case 5 -> {
                    System.out.print("Zadejte zemi: ");
                    String zeme = sc.nextLine();
                    spravce.vypsatLetenkyZeme(zeme);
                }

                case 6 -> {
                    System.out.print("Zadejte číslo letenky k odstranění: ");
                    String cislo = sc.nextLine();
                    spravce.odebratLetenku(cislo);
                }

                case 7 -> spravce.odstranitProbehleLetenky();

                case 0 -> System.out.println("Ukončuji program...");

                default -> System.out.println("Neplatná volba!");
            }
        } while (volba != 0);
    }
}