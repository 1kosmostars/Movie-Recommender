package netflix;

import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        // Загружаем данные из CSV
        CsvReader csvReader = new CsvReader();
        csvReader.load("movies.csv");

        List<Movie> movies = csvReader.getMovies();
        String[] featureNames = csvReader.getFeatureNames();
        double[] weights = csvReader.getWeights();

        RecommendationEngine engine = new RecommendationEngine();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Movie Recommendation ===\n");

        boolean running = true;
        while (running) {
            System.out.println("Choose option");
            System.out.println("1. Selection by film from the database");
            System.out.println("2. Selection based on personal preferences");
            System.out.println("3. Exit");
            System.out.print("Your Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter 1, 2 or 3.\n");
                continue;
            }

            switch (choice) {

                case 1 -> {
                    System.out.println("\nList of movies");
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println(i + ". " + movies.get(i).getName());
                    }
                    System.out.print("Enter movie index: ");

                    int index;
                    try {
                        index = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Incorrect input.\n");
                        break;
                    }

                    if (index < 0 || index >= movies.size()) {
                        System.out.println("Index out of range\n");
                        break;
                    }

                    Movie selectedMovie = movies.get(index);

                    // Исключаем выбранный фильм из поиска
                    List<Movie> otherMovies = new ArrayList<>(movies);
                    otherMovies.remove(selectedMovie);

                    List<Movie> recommendations = engine.getRecommendations(
                            otherMovies, selectedMovie.getFeatures(), weights, 3
                    );

                    System.out.println("\nyou chose " + selectedMovie.getName());
                    System.out.println("Similar Movies:");
                    for (int i = 0; i < recommendations.size(); i++) {
                        System.out.println((i + 1) + ". " + recommendations.get(i).getName());
                    }
                    System.out.println();
                }

                case 2 -> {
                    // --- Подбор по предпочтениям ---
                    double[] userFeatures = new double[featureNames.length];

                    System.out.println("\nRate each characteristic from 0 to 5:");
                    for (int i = 0; i < featureNames.length; i++) {
                        double rating = -1;
                        while (rating < 0 || rating > 5) {
                            System.out.print("Rate " + featureNames[i] + ": ");
                            try {
                                rating = Double.parseDouble(scanner.nextLine().trim());
                                if (rating < 0 || rating > 5) {
                                    System.out.println("Enter numver from 0 to 5.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Enter number.");
                                rating = -1;
                            }
                        }
                        userFeatures[i] = rating / 5.0;
                    }

                    List<Movie> recommendations = engine.getRecommendations(
                            movies, userFeatures, weights, 3
                    );

                    System.out.println("\nMovies that suit your preferences:");
                    for (int i = 0; i < recommendations.size(); i++) {
                        System.out.println((i + 1) + ". " + recommendations.get(i).getName());
                    }
                    System.out.println();
                }

                case 3 -> {
                    System.out.println("Goodbye");
                    running = false;
                }

                default -> System.out.println("Enter 1, 2 or 3\n");
            }
        }

        scanner.close();
    }
}