package javapgm;

import java.util.LinkedHashMap;
import java.util.Map;

public class practice_count_pgm {

	public static void main(String[] args) {

		String A = "Java is what and how java is used";

		String[] d = A.toLowerCase().trim().split("\\s+");

		Map<String, Integer> map = new LinkedHashMap<>();
		for (String word : d) {
			map.put(word, map.getOrDefault(word, 0) + 1);
		}

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		System.out.println(" next pgm is :");
		numbers_count_from_Array();
		System.out.println(" next pgm is :");
		char_count();
	}

	public static void numbers_count_from_Array() {

		int[] d1 = { 11, 22, 33, 44, 55, 22, 33 };

		Map<Integer, Integer> map = new LinkedHashMap<>();
		for (int num : d1) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

	}

	public static void char_count() {

		String str = "Selenium";
		char[] d2 = str.toCharArray();

		Map<Character, Integer> map = new LinkedHashMap<>();
		for (char ch : d2) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

	}

}
