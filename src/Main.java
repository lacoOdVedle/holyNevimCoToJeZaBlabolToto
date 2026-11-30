import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("Jana", 56));
        persons.add(new Person("Mary", 32));
        persons.add(new Person("Jack", 56));
        persons.add(new Person("déna", 12));
        persons.add(new Person("eliška", 87));
        persons.add(new Person("tyna", 14));

        List<String> adultNames = persons.stream()
                .filter(p -> p.getAge() > 18)
                .sorted(Comparator.comparingInt ( p->p.getName()
                .length()))
                .map(Person::getName)
                .toList();

        adultNames.forEach(System.out::println);

        Predicate<Integer> isEven = i -> i % 2 == 0;

        IntStream.rangeClosed(1, 10)
                .boxed()
                .filter(isEven)
                .forEach(System.out::println);


        Function<String, Integer>  lengthFn = s -> s.length();
        System.out.println(lengthFn.apply("Java"));

        List<Integer> numbers = List.of(1,2,3,4,5);

        Function<Integer, String> toText = n -> "Cislo: " + n;



    }
}