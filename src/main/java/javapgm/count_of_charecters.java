package javapgm;

public class count_of_charecters {
	public static void main(String[] args) {
		 String str = "Selenium";

		String ch = "e";
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			if(String.valueOf(str.charAt(i)).equalsIgnoreCase(ch))  {
				count++;
		}

		}
		 System.out.println("Occurrence of e: " + count);
	}

}
