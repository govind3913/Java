package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsExamples {
    //    private static List<Employee> getEmpList() {
//        return Arrays.asList(
//                new Employee("59-385-1088","Zacharias","Schwerin","zchwerin@gmail.com","Male","True",101146,0),
//                new Employee("73-274-6476","Kyle","Frudd","kfrudd1@ovh.net","Male","FALSE",29310,2),
//                new Employee("85-939-9584","Axe","Gumb","agumb2@twitter.com","Female","FALSE",62291,4),
//                new Employee("08-180-8292","Robinet","Batterham","rbatterham3@last.fm","Male","FALSE",142439,4),
//                new Employee("21-825-2623","Ulick","Burrel","uburrel4@google.ru","Male","FALSE",128764,5),
//                new Employee("66-708-5539","Tailor","Ridding","Ridding","Female","FALSE",152924,4),
//                new Employee("81-697-2363","Joete","Braybrooke","jbraybrooke6@prnewswire.com","Male","TRUE",128907,0),
//                new Employee("63-019-1110","Elroy","Baverstock","ebaverstock7@ehow.com","Male","TRUE",2510,0)
//        );
//    }
    public static void main(String[] args) {
        // Example of using Java Streams to filter and process a list of integers
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Filter even numbers and print them
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);

        // Map numbers to their squares and collect them into a list
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Squares: " + squares);
        // List<Employee> empList = getEmpList();

        //filter employees list with gender
//        empList.stream().filter(emp -> emp.getGender().equalsIgnoreCase("Male")).forEach(System.out::println);
//        // filter employee list with rating ascending order
//        empList.stream().sorted(Comparator.comparing(Employee::getRating)).forEach(System.out::println);
//        // filter employee list with rating descending order
//        empList.stream().sorted(Comparator.comparing(Employee::getRating).reversed()).forEach(System.out::println);
//        // filter employee list with salary and rating
//        empList.stream().sorted(Comparator.comparing(Employee::getSalary))
//                .sorted(Comparator.comparing(Employee::getRating)).forEach(System.out::println);
    }


}
