import java.time.LocalDate;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDate today = LocalDate.now();

        int year = today.getYear();
        int month = today.getMonthValue();
        int day = today.getDayOfMonth();

        System.out.print("Arbeitsbeginn (H): ");
        int h1 = scanner.nextInt();
        System.out.print("Arbeitsbeginn (Min): ");
        int m1 = scanner.nextInt();

        System.out.print("Arbeitsende (H): ");
        int h2 = scanner.nextInt();
        System.out.print("Arbeitsende (Min): ");
        int m2 = scanner.nextInt();

        LocalDateTime beginn = LocalDateTime.of(year, month, day, h1, m1);
        LocalDateTime ende = LocalDateTime.of(year, month, day, h2, m2);

        if (ende.isBefore(beginn)) {
            ende = ende.plusDays(1);
        }

        Duration arbeitsdauer = Duration.between(beginn, ende);
        long stunden = arbeitsdauer.toHours();
        int minuten = arbeitsdauer.toMinutesPart();

        System.out.println("\n--- Liefervorgang berechnen ---");
        System.out.print("Bestelldatum (Format YYYY-MM-DD): ");
        String bestell_input = scanner.next();
        LocalDate bestell_datum = LocalDate.parse(bestell_input);

        System.out.print("Auslieferungsdatum (Format YYYY-MM-DD): ");
        String ausliefer_input = scanner.next();
        LocalDate ausliefer_datum = LocalDate.parse(ausliefer_input);

        long dauer_vorgang = ChronoUnit.DAYS.between(bestell_datum, ausliefer_datum);

        System.out.println("Datum: " + today);
        System.out.printf("Arbeitszeit: %02d:%02d bis %02d:%02d Uhr\n",
                beginn.getHour(), beginn.getMinute(),
                ende.getHour(), ende.getMinute());

        System.out.println("Netto-Arbeitszeit: " + stunden + " Std. und " + minuten + " Min.");

        System.out.println("\nLiefer-Details:");
        System.out.println("Bestellt am: " + bestell_datum);
        System.out.println("Geliefert am: " + ausliefer_datum);
        System.out.println("Dauer des Vorgangs: " + dauer_vorgang + " Tage");
    }
}