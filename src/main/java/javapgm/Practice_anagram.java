package javapgm;

public class Practice_anagram {

	public static void main(String[] args) {

		String S = "Madam";

		String rev = "";

		for (int i = S.length() - 1; i >= 0; i--) {
			rev = rev + S.charAt(i);
		}
		if (S.equalsIgnoreCase(rev)) {
			System.out.println("string is a pallindrome");
		} else {
			System.out.println("Not a pallindrome");
		}
	}

}
