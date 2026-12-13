import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Sample
{
	public static void main(String[] args) {
		Stream.iterate(new int[] {0, 1}, f -> new int[] {f[1], f[0]+f[1]})
				.limit(10)
				.map(f -> f[0])
				.forEach(i ->System.out.print(i+" "));


		String[] strarr= { "I am a #java programmer",
				"I know the #dotnet programming also",
				"#microservice programming with #java",
				"spring #boot services"
		};

		Set<String> set = Arrays.stream(strarr).flatMap(s -> Arrays.stream(s.split(" "))).filter(s-> s.startsWith("#")).collect(Collectors.toSet());
			System.out.println(set);

	}
}

