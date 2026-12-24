package javapgm;

import java.util.LinkedHashMap;
import java.util.Map;

public class occurence_of_words {




	public static void main(String[] args) {

		String str = "Java is good and java is bad";
		String [] d = str.toLowerCase().trim().split("\\s+");

		Map <String, Integer> map = new LinkedHashMap<>();

	for(String word : d) {
		map.put(word,map.getOrDefault(word,0)+1);
	}
for(Map.Entry<String, Integer> entry : map.entrySet())
{
	System.out.println(entry.getKey()+ " : "+ entry.getValue());

		}
	}

}

