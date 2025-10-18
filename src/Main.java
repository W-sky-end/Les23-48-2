import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = List.of(
                new Movie("Inception", "Sci-Fi", 9),
                new Movie("Titanic", "Drama", 8),
                new Movie("The Room", "Drama", 3),
                new Movie("Interstellar", "Sci-Fi", 10),
                new Movie("Joker", "Thriller", 7),
                new Movie("The Dark Knight", "Action", 9),
                new Movie("Shrek", "Animation", 8),
                new Movie("Frozen", "Animation", 7)
        );

        movies.stream().filter(m -> m.getRating() <3).
                sorted(Comparator.comparing(Movie::getTitle)).
                forEach(System.out::println);

        movies.stream().mapToInt(Movie::getRating).average().ifPresent(System.out::println);

        Map<String, Long> grouped = movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));

        grouped.forEach((genre, count) -> System.out.println(genre + ": " + count));

        movies.stream().max(Comparator.comparing(Movie::getTitle)).ifPresent(System.out::println);

        String titles = movies.stream()
                .map(Movie::getTitle)
                .collect(Collectors.joining(" , "));
        System.out.println(titles);

        movies.stream()
                .sorted(Comparator.comparing(Movie::getGenre)
                        .thenComparing(Movie::getRating))
                .forEach(System.out::println);

    }
}
