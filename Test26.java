import java.util.Scanner;

public class Test26 {

    // رنگ‌ها
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ظرفیت 10 کالا
        String[] artikel = new String[10];
        double[] preis = new double[10];
        int[] menge = new int[10];

        int count = 0;  // تعداد کالاهای ذخیره شده

        while (true) {

            System.out.println(CYAN + "\n=== MENÜ ===" + RESET);
            System.out.println("1) Artikel hinzufügen");
            System.out.println("2) Rechnung anzeigen");
            System.out.println("3) Beenden");
            System.out.print("Auswahl: ");

            int wahl = sc.nextInt();
            sc.nextLine(); // fix scanner

            if (wahl == 1) {
                if (count == 10) {
                    System.out.println(RED + "Maximum 10 Artikel erlaubt!" + RESET);
                    continue;
                }

                System.out.print("Artikelname: ");
                artikel[count] = sc.nextLine();

                System.out.print("Preis: ");
                preis[count] = sc.nextDouble();

                System.out.print("Menge: ");
                menge[count] = sc.nextInt();
                sc.nextLine();

                count++;
                System.out.println(GREEN + "Artikel gespeichert!" + RESET);
            }

            else if (wahl == 2) {

                System.out.println(CYAN + "\n================== RECHNUNG ==================" + RESET);

                System.out.printf("%-15s %10s %8s %12s%n",
                        "Artikel", "Preis (€)", "Menge", "Gesamt (€)");

                System.out.println("-------------------------------------------------------------");

                double summe = 0;

                for (int i = 0; i < count; i++) {
                    double gesamt = preis[i] * menge[i];
                    summe += gesamt;

                    System.out.printf("%-15s %10.2f %8d %12.2f%n",
                            artikel[i], preis[i], menge[i], gesamt);
                }

                System.out.println("-------------------------------------------------------------");

                System.out.printf(YELLOW + "%-15s %30.2f Euro%n" + RESET,
                        "Summe:", summe);

                System.out.println(CYAN + "==============================================\n" + RESET);
            }

            else if (wahl == 3) {
                System.out.println(GREEN + "Programm beendet!" + RESET);
                break;
            }

            else {
                System.out.println(RED + "Ungültige Eingabe!" + RESET);
            }
        }

    }
}
