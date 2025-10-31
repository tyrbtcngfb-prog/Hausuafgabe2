package h3;

public class H2_main {

	public static void main(String[] args) {
		int i = 210;
		int j = 102;
		int k = -10;
		if (i > j) { // Ausdruck 1
			if (i > 200) { // Ausdruck 2
				if (j > 100) { // Ausdruck 3
					k = 3; // alle drei wahr
				} else {
					k = 2; // 1 und 2 wahr, 3 falsch
				}
			} else if (!(i > 200) && !(j > 100)) {
				k = 1; // 1 wahr, 2 und 3 falsch
			}
		} else if (!(i > j) && !(i > 200) && !(j > 100)) {
			k = 4; // alle falsch
		} else {
			k = -10; // alle anderen Fälle
		}
		System.out.println("i = " + i + ", j = " + j + ", k = " + k);
	}

	// TODO Auto-generated method stub

}
