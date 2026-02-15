import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String dbFileName = "movies.csv";

        String[] featureNames;

        double[] weights;

        List<Movie> movies = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(dbFileName))) {
            String headerLine = br.readLine();
            String[] headers = headerLine.split(",");
            featureNames = new String[headers.length - 1];
            for (int i = 1; i < headers.length; i++) {
                featureNames[i - 1] = headers[i];
            }

            String weightLine = br.readLine();
            String[] weightParts = weightLine.split(",");
            weights = new double[weightParts.length - 1];
            for (int i = 1; i < weightParts.length; i++) {
                weights[i - 1] = Double.parseDouble(weightParts[i]);
            }

            String line = br.readLine();
            while (line != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                String title = parts[0];
                double[] features = new double[parts.length - 1];
                for (int i = 1; i < parts.length; i++) {
                    features[i - 1] = Double.parseDouble(parts[i]);
                }
                movies.add(new Movie(title, features));
                line = br.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error reading db file: " + e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n======================");
            System.out.println("1. Match by movie from the list");
            System.out.println("2. Match by preferences");
            System.out.println("3. Exit");
            System.out.print("Choose an option(1 - 3)): ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            System.out.println("-----------------------------------");


            switch (choice) {
                case 1:
                    System.out.println("\nAvailable movies:");
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println(i + ". " + movies.get(i).getTitle());
                    }
                    System.out.print("Choose a movie by index: ");
                    int movieIndex;

                    try {
                        movieIndex = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Try again.");
                        break;
                    }

                    if (movieIndex < 0 || movieIndex >= movies.size()) {
                        System.out.println("Invalid input. Try again.");
                        break;
                    }

                    Movie selectedMovie = movies.get(movieIndex);
                    List<Movie> candidates = new ArrayList<>(movies);
                    candidates.remove(movieIndex);
                    List<Movie> recommendations = RecommendationEngine.getRecommendations(candidates, selectedMovie.getFeatures(), weights, 3);

                    System.out.println("\nMovies similar to \"" + selectedMovie.getTitle() + "\":");
                    for (int i = 0; i < recommendations.size(); i++) {
                        System.out.printf("%d. %s \n", i + 1, recommendations.get(i).getTitle());
                    }
                    break;

                case 2:
                    double[] userFeatures = new double[featureNames.length];
                    for (int i = 0; i < featureNames.length; i++) {
                        System.out.print("Rate " + featureNames[i] + " (0 - 5): ");
                        double rating;

                        try {
                            rating = Double.parseDouble(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Try again.");
                            i--;
                            continue;
                        }

                        if (rating < 0 || rating > 5) {
                            System.out.println("Invalid input. Try again.");
                            i--;
                            continue;
                        }

                        userFeatures[i] = rating / 5.0;
                    }

                    List<Movie> prefRecommendations = RecommendationEngine.getRecommendations(movies, userFeatures, weights, 3);

                    System.out.println("\nRecommended movies based on your preferences:");
                    for (int i = 0; i < prefRecommendations.size(); i++) {
                        System.out.printf("%d. %s\n", i + 1, prefRecommendations.get(i).getTitle());
                    }
                    break;

                case 3:
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please choose 1 - 3.");
            }
        }
    }
}
