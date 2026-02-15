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

        System.out.println("=== Система рекомендации фильмов ===\n");

        boolean running = true;
        while (running) {
            System.out.println("Выберите опцию:");
            System.out.println("1. Подбор по фильму из базы");
            System.out.println("2. Подбор по личным предпочтениям");
            System.out.println("3. Выход");
            System.out.print("Ваш выбор: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите число 1, 2 или 3.\n");
                continue;
            }

            switch (choice) {

                case 1 -> {
                    // --- Подбор по фильму из базы ---
                    System.out.println("\nСписок фильмов:");
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println(i + ". " + movies.get(i).getName());
                    }
                    System.out.print("Введите индекс фильма: ");

                    int index;
                    try {
                        index = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректный ввод.\n");
                        break;
                    }

                    if (index < 0 || index >= movies.size()) {
                        System.out.println("Индекс вне диапазона.\n");
                        break;
                    }

                    Movie selectedMovie = movies.get(index);

                    // Исключаем выбранный фильм из поиска
                    List<Movie> otherMovies = new ArrayList<>(movies);
                    otherMovies.remove(selectedMovie);

                    List<Movie> recommendations = engine.getRecommendations(
                            otherMovies, selectedMovie.getFeatures(), weights, 3
                    );

                    System.out.println("\nВы выбрали: " + selectedMovie.getName());
                    System.out.println("Похожие фильмы:");
                    for (int i = 0; i < recommendations.size(); i++) {
                        System.out.println((i + 1) + ". " + recommendations.get(i).getName());
                    }
                    System.out.println();
                }

                case 2 -> {
                    // --- Подбор по предпочтениям ---
                    double[] userFeatures = new double[featureNames.length];

                    System.out.println("\nОцените каждую характеристику от 0 до 5:");
                    for (int i = 0; i < featureNames.length; i++) {
                        double rating = -1;
                        while (rating < 0 || rating > 5) {
                            System.out.print("Rate " + featureNames[i] + ": ");
                            try {
                                rating = Double.parseDouble(scanner.nextLine().trim());
                                if (rating < 0 || rating > 5) {
                                    System.out.println("Введите значение от 0 до 5.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Введите число.");
                                rating = -1;
                            }
                        }
                        // Нормализуем от 0-5 к 0.0-1.0
                        userFeatures[i] = rating / 5.0;
                    }

                    List<Movie> recommendations = engine.getRecommendations(
                            movies, userFeatures, weights, 3
                    );

                    System.out.println("\nФильмы, подходящие вашим предпочтениям:");
                    for (int i = 0; i < recommendations.size(); i++) {
                        System.out.println((i + 1) + ". " + recommendations.get(i).getName());
                    }
                    System.out.println();
                }

                case 3 -> {
                    System.out.println("До свидания!");
                    running = false;
                }

                default -> System.out.println("Введите 1, 2 или 3.\n");
            }
        }

        scanner.close();
    }
}