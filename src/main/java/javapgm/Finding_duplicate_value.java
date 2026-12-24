package javapgm;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Finding_duplicate_value {



	public static void main(String[] args) {

		int [] arr = {1,1,12,21,21,33,45,67,55};

		Set <Integer> seen = new HashSet<>();
		Set<Integer> duplicate = new LinkedHashSet<>();

		for( int num : arr)
		{
			if(!seen.add(num)) {
				duplicate.add(num);
		}

		}
		System.out.print("The duplicate values are :"+ duplicate);
	}

}
