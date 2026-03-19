import java.util.Scanner;

public class geldanalage {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		int laufzeit;
		double anlagebetrag;
		int auswahl;

		System.out.println("Anlagebetrag:");

		anlagebetrag = scanner.nextDouble();

		System.out.println("Laufzeit:");
		laufzeit = scanner.nextInt();

		System.out.println("Wählen sie eins der folgenden möglichkeiten aus: ");

		System.out.println(" ----------------------^-----------------------------------------------\r\n"
				+ "1 1,5 % Verzinsung ohne Bonuszahlung\r\n" + "2 0,7 % Verzinsung mit 15 Euro Bonuszahlung\r\n"
				+ "3 0,4 % Verzinsung mit 20 Euro Bonuszahlung\r\n" + "4 0,1 % Verzinsung mit 50 Euro Bonuszahlung\r\n"
				+ "5 Fertig\r\n" + "--------------------------------------------------------------------");

		do {
			System.out.println("Bitte wählen sie eine möglichkeit 1-5 aus");

			auswahl = scanner.nextInt();

		} while (auswahl < 1 || auswahl > 5);

		double zinsen = 0;
		int bonus = 0;

		switch (auswahl) {

		case 1:
			zinsen = 1.5;
			break;

		case 2:
			zinsen = 0.7;
			bonus = 15;
			break;

		case 3:
			zinsen = 0.4;
			bonus = 20;
			break;

		case 4:
			zinsen = 0.1;
			bonus = 50;
			break;

		default:
			System.out.println("Fertig");
		}
		if (zinsen > 0)
			System.out.println("Ihr Anlagebetrag nach " + laufzeit + " Jahr/en beträgt: "
					+ berechneGuthaben(zinsen, bonus, anlagebetrag, laufzeit) + "€");

	}

	public static double berechneGuthaben(double zinsen, int bonus, double anlagebetrag, int laufzeit) {

		double guthaben = anlagebetrag;

		for (int i = 0; i < laufzeit; i++)
			guthaben += guthaben * zinsen / 100 + bonus;

		return guthaben;

	}

}
