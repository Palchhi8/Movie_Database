import java.util.*;
import java.io.*;

class Movie {
    String title;
    int year;
    double rating;

    Movie(String title, int year, double rating) {
        this.title = title;
        this.year = year;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return title + " - " + year + " - " + rating;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int N = sc.nextInt();
        sc.nextLine();

        List<Movie> movies = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            String line = sc.nextLine();
            Movie m = parseMovieLine(line);
            movies.add(m);
        }

        if (!sc.hasNextInt()) return;
        int Q = sc.nextInt();
        sc.nextLine(); 

        for (int qi = 0; qi < Q; qi++) {
            if (!sc.hasNextLine()) break;
            String query = sc.nextLine().trim();

            if (query.equals("ALL")) {
                for (Movie m : movies) {
                    System.out.println(m);
                }
            } else {
                String[] parts = query.split("\\s+");
                if (parts.length == 2 && parts[0].equals("YEAR")) {
                    int y = Integer.parseInt(parts[1]);
                    int count = 0;
                    for (Movie m : movies) {
                        if (m.year == y) {
                            System.out.println(m);
                            count++;
                        }
                    }
                    if (count == 0) System.out.println("No movies found");
                } else if (parts.length == 2 && parts[0].equals("RATING")) {
                    double thr = Double.parseDouble(parts[1]);
                    int count = 0;
                    for (Movie m : movies) {
                        if (m.rating > thr) {
                            System.out.println(m);
                            count++;
                        }
                    }
                    if (count == 0) System.out.println("No movies found");
                }
               
            }
        }

        sc.close();
    }

    private static Movie parseMovieLine(String line) {

        String[] tokens = line.trim().split("\\s+");
        int len = tokens.length;

        int year = Integer.parseInt(tokens[len - 2]);
        double rating = Double.parseDouble(tokens[len - 1]);

     
        String title = String.join(" ", Arrays.copyOfRange(tokens, 0, len - 2));

        return new Movie(title, year, rating);
    }
}
