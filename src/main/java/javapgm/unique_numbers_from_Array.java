package javapgm;

import java.util.LinkedHashSet;
import java.util.Set;

public class unique_numbers_from_Array {




	public static void main(String[] args) {
		int [] arr = {1,11,2,22,11,2,45,35};


		Set <Integer> unique = new LinkedHashSet<>();

		for(int num : arr) {
			unique.add(num);
		}
System.out.println("unique no. are "+ unique);
	}

}
