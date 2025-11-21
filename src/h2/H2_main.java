package h2;

public class H2_main {
	public static void main (String[] args) {
		int n = 299;
		int digits = 0;
		int [] a = new int[9];
		
		digits = 0;
		int temp = n;
		
		if (temp == 0) {
			digits = 1;
		} else {
			while (temp > 0) {
				digits++;
				temp /= 10;
			}
		}
		temp = n;
		int position = a.length - 1;
		while (temp > 0) {
			a[position] = temp % 10;
			temp /= 10;
			position--;
		}
		System.out.println("n: " + n);
		System.out.println("Digits: " + digits);
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}
}
