package streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class DuplicateCharactors
{
	public static void main(String[] args) {
		String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();
		Map<String, Long>charCountMap = 
							Arrays.stream(inputString.split(""))
									.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
;
		
		List<String> nonRepeatedChar = charCountMap.entrySet()
												.stream()
												.filter(entry ->entry.getValue() == 1)
												.map(entry ->entry.getKey())
												.collect(Collectors.toList());
												
    charCountMap.entrySet()
												.stream()
												.filter(entry ->entry.getValue() > 1)
												.forEach(entry -> System.out.println(entry.getKey() + " - " + entry.getValue()));

		int[] a = {1, 2, 3, 4, 58,5, 6, 7, 8, 9,10,8,6,7};
		Arrays.stream(a).boxed().sorted(Comparator.reverseOrder()).forEach(System.out::print);

		System.out.println("Non repeating Characters"+nonRepeatedChar);
		System.out.println("charators count"+charCountMap);
		//System.out.println("Duplicate charactors"+repeatedChar);
		
	}
}



