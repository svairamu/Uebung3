package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben = -100;
		double monEingang = 200;
		int rating = -2;
		boolean warnhinweis = true;
		boolean negativ = false;
		
		negativ = false;
		warnhinweis = false;
		
		if (guthaben < 0) {
			negativ = true;
		}
		if (guthaben > 0) {
			rating = rating + 3;
		}
		if (guthaben == 0) {
			rating  = rating + 2;
		}
		if (guthaben < 0 && monEingang >= - guthaben) {
			rating = rating + 1;
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)) {
			rating = rating - 1;
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			warnhinweis = true;
		}
		System.out.println(guthaben);
		System.out.println(monEingang);
		System.out.println(rating);
		System.out.println(warnhinweis);
		System.out.println(negativ);
	}
}