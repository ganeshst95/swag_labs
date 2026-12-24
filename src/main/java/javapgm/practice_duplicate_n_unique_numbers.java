package javapgm;


import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class practice_duplicate_n_unique_numbers {



	public static void main(String[] args) {



		//for duplicate numbers
		int [] ar = {11,467,835,738,253,11,467,253};

		Set<Integer> seen = new HashSet<>();
		Set<Integer> duplicate = new LinkedHashSet<>();

		for(int num : ar)
		{
			if(!seen.add(num))
			{
				duplicate.add(num);

			}
		}
			System.out.println("The Duplicate No. are "+duplicate);


		// For Unique

	int [] ar1 = {11,467,835,738,253,11,467,253};


	Map<Integer, Integer> count = new LinkedHashMap<>();
    for (int num : ar1) {
        count.put(num, count.getOrDefault(num, 0) + 1);
    }

    System.out.print("The unique numbers are: ");
    for (Map.Entry<Integer, Integer> e : count.entrySet()) {
        if (e.getValue() == 1) {
            System.out.print(e.getKey() + " ");
        }
}
	}
}







































