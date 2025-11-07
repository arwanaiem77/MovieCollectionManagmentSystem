package application;

import java.util.ArrayList;

public class MovieRecords {
	private int movieId;
	private String title;
	private String director;
	private String genre;
	private int releaseYear;
	private int rating;
	static MyList<MovieRecords> movieList =new MyList<MovieRecords>(100);

	public MovieRecords(int movieId, String title, String director, String genre, int releaseYear, int rating) {
		super();
		this.movieId = movieId;
		this.title = title;
		this.director = director;
		this.genre = genre;
		this.releaseYear = releaseYear;
		this.rating = rating;
	}
	public int getMovieId() {
		return movieId;
	}
	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDirector() {
		return director;
	}
	public void setDirector(String director) {
		this.director = director;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public int getReleaseYear() {
		return releaseYear;
	}
	public void setReleaseYear(int releaseYear) {
		this.releaseYear = releaseYear;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public MyList getMovieList() {
		return movieList;
	}
	public void setMovieList(MyList movieList) {
		this.movieList = movieList;
	} 
	

}
