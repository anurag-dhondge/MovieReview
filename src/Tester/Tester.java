package Tester;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import Entity.Genre;
import Entity.Movie;
import Exception.InvalidReview;
import Exception.ReviewnotFount;
import Service.Service;

public class Tester {
    private static final Scanner sc = new Scanner(System.in);
    private static final Service service = new Service();

    public static void main(String[] args) {
    	System.out.println("======================================================================");
 
    	System.out.println("                      Movie Rating System                             ");
    	
    	System.out.println("======================================================================");
    	
        while (true) {
            System.out.println("\n1. Add Review");
            System.out.println("2. View Reviews by Movie Name");
            System.out.println("3. Update Rating");
            System.out.println("4. Delete Review");
            System.out.println("5. View Reviews by Reviewer Name");
            System.out.println("6. Display All Reviews");
            System.out.println("0. Exit");
            System.out.print("\n\nEnter your Choice: ");

            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Review ID: ");
                        String id = sc.nextLine();

                        System.out.print("Movie Name: ");
                        String movie = sc.nextLine();

                        System.out.print("Genre: ");
                        Genre genre = Genre.valueOf(sc.nextLine().toUpperCase());

                        System.out.print("Reviewer Name: ");
                        String reviewer = sc.nextLine();

                        System.out.print("Rating (1-5): ");
                        double rating = Double.parseDouble(sc.nextLine());

                        System.out.print("Review Date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());

                        System.out.print("Comments: ");
                        String comments = sc.nextLine();

                        //service.addReview(new Movie(id, movie, genre, reviewer, rating, date, comments));
                        System.out.println("Review added successfully.");
                    }
                    case "2" -> {
                        System.out.print("Movie Name: ");
                        String movie = sc.nextLine();
                        printList(service.getByMovieName(movie), "No reviews found for " + movie);
                    }
                    case "3" -> {
                        System.out.print("Review ID: ");
                        String id = sc.nextLine();
                        System.out.print("New Rating: ");
                        double rating = Double.parseDouble(sc.nextLine());
                        service.updateRating(id, rating);
                        System.out.println("Rating updated.");
                    }
                    case "4" -> {
                        System.out.print("Review ID: ");
                        String id = sc.nextLine();
                        service.deleteReview(id);
                        System.out.println("Review deleted.");
                    }
                    case "5" -> {
                        System.out.print("Reviewer Name: ");
                        String reviewer = sc.nextLine();
                        printList(service.getByReviewerName(reviewer), "No reviews by " + reviewer);
                    }
                    case "6" -> printList(service.getAllReviews(), "No reviews available.");
                    case "0" -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> throw new InvalidReview("Invalid choice: " + choice);
                }
            } catch (InvalidReview | ReviewnotFount e) {
                System.out.println("[Error] " + e.getMessage());
            } catch (IllegalArgumentException | DateTimeParseException e) {
                System.out.println("[Input Error] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[Unexpected Error] " + e.getMessage());
            }
            
            System.out.println("======================================================================");
        }
    }

    private static void printList(List<Movie> list, String emptyMsg) {
        if (list == null || list.isEmpty()) {
            System.out.println(emptyMsg);
        } else {
            list.forEach(System.out::println);
        }
    }
}


//    private static void runTests() {
//        try { service.addReview(new Movie("R106", "Dune", Genre.SCIFI, "Ananya", 4.7, LocalDate.now(), "Good")); System.out.println("TC1 OK"); }
//        catch (Exception e) { System.out.println("TC1: " + e.getMessage()); }
//
//        try { service.addReview(new Movie("R101", "Inception", Genre.SCIFI, "Test", 4.0, LocalDate.now(), "Dup")); }
//        catch (Exception e) { System.out.println("TC2: " + e.getMessage()); }
//
//        try { service.addReview(new Movie("R107", "Dune", Genre.SCIFI, "Test", 5.5, LocalDate.now(), "High")); }
//        catch (Exception e) { System.out.println("TC3: " + e.getMessage()); }
//
//        try { service.addReview(new Movie("R108", "Dune", Genre.SCIFI, "Test", 4.0, LocalDate.now().plusDays(1), "Future")); }
//        catch (Exception e) { System.out.println("TC4: " + e.getMessage()); }
//
//        printList(service.getByMovieName("Inception"), "TC5: Not found");
//
//        try { service.updateRating("R999", 4.5); }
//        catch (Exception e) { System.out.println("TC6: " + e.getMessage()); }
//
//        try { service.deleteReview("R105"); System.out.println("TC7 OK"); }
//        catch (Exception e) { System.out.println("TC7: " + e.getMessage()); }
//
//        printList(service.getByReviewerName("Nobody"), "TC8: Not found");
//    }
//}