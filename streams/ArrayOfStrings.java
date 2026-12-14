package streams;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class ArrayOfStrings {
// Find words starring with # without duplicates
    public static void main(String[] args) {
        String[] strarr= { "I am a #java programmer",
                "I know the #dotnet programming also",
                "#microservice programming with #java",
                "spring #boot services"
        };

        Set<String> words =  Arrays.stream(strarr).flatMap(s -> Arrays.stream(s.split(" ")))
                .filter(s -> s.startsWith("#"))
                .collect(Collectors.toSet());
       System.out.println(words);

    }
}

//output: [#java, #boot, #dotnet, #microservice]