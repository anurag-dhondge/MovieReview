package Entity;

import java.time.LocalDate;
import java.util.Objects;

public class Movie 
{
	private final String Review_Id;
	private String Movie_Name;
	private Genre genre;
	private String Reviewer_Name;
	private Double Rating;
	private LocalDate Date;
	private String Comments;
	
	public Movie(String Review_Id,String Movie_Name,Genre genre,String Reviewer_Name,Double Rating,LocalDate Date,String Comments)
	{
		this.Review_Id = Review_Id;
		this.Movie_Name = Movie_Name;
		this.genre = genre;
		this.Reviewer_Name = Reviewer_Name;
		this.Rating = Rating;
		this.Date = Date;
		this.Comments = Comments;
	}

	public String getMovie_Name() {
		return Movie_Name;
	}

	public void setMovie_Name(String movie_Name) {
		Movie_Name = movie_Name;
	}

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	public String getReviewer_Name() {
		return Reviewer_Name;
	}

	public void setReviewer_Name(String reviewer_Name) {
		Reviewer_Name = reviewer_Name;
	}

	public Double getRating() {
		return Rating;
	}

	public void setRating(Double rating) {
		Rating = rating;
	}

	public LocalDate getDate() {
		return Date;
	}

	public void setDate(LocalDate date) {
		Date = date;
	}

	public String getComments() {
		return Comments;
	}

	public void setComments(String comments) {
		Comments = comments;
	}

	public String getReview_Id() {
		return Review_Id;
	}

	@Override
	public String toString() {
		return "Movie [Review_Id=" + Review_Id + ", Movie_Name=" + Movie_Name + ", genre=" + genre + ", Reviewer_Name="
				+ Reviewer_Name + ", Rating=" + Rating + ", Date=" + Date + ", Comments=" + Comments + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Comments, Date, Movie_Name, Rating, Review_Id, Reviewer_Name, genre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movie other = (Movie) obj;
		return Objects.equals(Comments, other.Comments) && Objects.equals(Date, other.Date)
				&& Objects.equals(Movie_Name, other.Movie_Name) && Objects.equals(Rating, other.Rating)
				&& Objects.equals(Review_Id, other.Review_Id) && Objects.equals(Reviewer_Name, other.Reviewer_Name)
				&& genre == other.genre;
	}

}
