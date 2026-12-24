package javapgm;

public class practice_reverse_String_n_array {

	public static void main(String[] args) {
		String str = "Selenium";

		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}

		System.out.println("The Reverse string is : " + rev);
		reverse_array();
	}

	public static void reverse_array() {
		int[] arr = { 26, 61, 86, 99 };

		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i]+" ");
		}

	}
}
