package Service;

import Entity.Genre;
import Entity.Movie;
import Exception.InvalidReview;
import Exception.ReviewnotFount;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Service 
{
    private final Map<String, Movie> reviews = new LinkedHashMap<>();

    public Service() {
        LocalDate today = LocalDate.now();
        reviews.put("1", new Movie("1", "a", Genre.SCIFI , "f", 4.0, today.minusDays(10), "No"));
        reviews.put("2", new Movie("2", "b", Genre.SCIFI , "g", 4.1, today.minusDays(8) , "No"));
        reviews.put("3", new Movie("3", "c", Genre.DRAMA , "h", 4.2, today.minusDays(6) , "No"));
        reviews.put("4", new Movie("4", "d", Genre.ACTION, "i", 4.3, today.minusDays(4) , "No"));
        reviews.put("5", new Movie("5", "e", Genre.COMEDY, "j", 4.4, today.minusDays(2) , "No"));
    }
    
    public List<Movie> getByMovieName(String name) {
        return filterReviews(m -> name.equals(m.getMovie_Name()));
    }

    public List<Movie> getByReviewerName(String name) {
        return filterReviews(m -> name.equals(m.getReviewer_Name()));
    }

    public List<Movie> getAllReviews() {
        return new ArrayList<>(reviews.values());
    }

    public void updateRating(String id, double newRating) throws ReviewnotFount, InvalidReview {
        checkRating(newRating);
        Movie m = reviews.get(id);
        if (m == null) throw new ReviewnotFount("Review not found by id: " + id);
        m.setRating(newRating);
    }

    public void deleteReview(String id) throws ReviewnotFount {
        if (reviews.remove(id) == null)
            throw new ReviewnotFount("Review not found by id: " + id);
    }

    private void checkRating(double rating) throws InvalidReview {
        if (rating < 1.0 || rating > 5.0)
            throw new InvalidReview("Rating must be between 1.0 and 5.0.");
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private List<Movie> filterReviews(java.util.function.Predicate<Movie> condition) 
    {
        List<Movie> out = new ArrayList<>();
        for (Movie m : reviews.values()) 
        {
            if (condition.test(m)) out.add(m);
        }
        return out;
    }
}


/*Problem Statement

Create a Java application called MovieReviewService using a suitable data structure (DS), and add a Tester class to demonstrate the following functionalities.

Movie Review Details:

   Each movie review must contain the following details:
	Review ID: Unique string
	Movie Name: String
	Movie Genre : enum (ACTION, COMEDY, DRAMA, THRILLER, ROMANCE, HORROR, SCI_FI, DOCUMENTARY)
	Reviewer Name: String
	Rating: double (between 1.0 and 5.0)
	Review Date: LocalDate
	Review Comments: String

1. Initialize Movie Reviews
	At the beginning of the application, add at least 5 sample movie reviews to the suitable data structure.
	Ensure that each review has a unique review ID.

2. Add a New Movie Review	
	Accept all movie review details from the user and insert the review into the data structure.
	Validation rules:
	Review ID must be unique.
	Rating must be between 1.0 and 5.0, inclusive.
	Review date must not be a future date.
	Movie name, reviewer name, and review comments must not be blank.
	In case of invalid inputs, throw an appropriate custom exception and handle it in a centralized manner in the MovieReviewService Tester.

3. View Reviews by Movie Name
	Input: Movie name.
	Output: Display all reviews submitted for the specified movie.
	If no reviews are available for the given movie, display a suitable message.

4. Update a Movie Review
	Input: Review ID and new rating.
	In case of an invalid review ID, throw a custom exception with a suitable error message.
	In case of success, update the rating of the specified review.
	Ensure that the new rating is between 1.0 and 5.0, inclusive. If the rating is invalid, throw a custom exception.

5. Delete a Movie Review
	Input: Review ID.
	In case of an invalid review ID, throw a custom exception with a suitable error message.
	In case of success, remove the specified review from the data structure.

6. View Reviews by Reviewer Name	
	Input: Reviewer name.
	Output: Display all movie reviews submitted by the specified reviewer.

	If no reviews are available for the given reviewer, display a suitable message.

	Implementation Requirements:
		Create a MovieReview class to represent a movie review.
		Create a MovieReviewService class to implement the business logic.
			Create suitable custom exception classes for validation errors and invalid review operations.
		Use a suitable Java collection to store the movie reviews.
		Use a centralized exception-handling mechanism in the Tester class.
		Implement a menu-driven application to test all the functionalities.
		Override the toString() method in MovieReview to display review details clearly.

Suggested Test Cases:
Add a review with a new ID and valid details
Review added successfully

2. Add a review with a duplicate ID
Custom exception

3. Add a review with a rating of 5.5
Custom exception

4. Add a review with a future review date
Custom exception

5. Search reviews by an existing movie name
Display matching reviews

6. Update the rating using an invalid review ID
Custom exception

7. Delete a review using a valid review ID
Review deleted successfully

8. Search reviews by an unknown reviewer
Suitable message displayed*/