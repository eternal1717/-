package bean;

import java.io.Serializable;
import java.sql.Timestamp;

public class Anime implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String title;
    private String description;
    private String genre;
    private int episodes;
    private int releaseYear;
    private String director;
    private String studio;
    private double rating;
    private String imagePath;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public Anime() {}
    
    public Anime(String title, String description, String genre, int episodes, 
                 int releaseYear, String director, String studio, double rating) {
        this.title = title;
        this.description = description;
        this.genre = genre;
        this.episodes = episodes;
        this.releaseYear = releaseYear;
        this.director = director;
        this.studio = studio;
        this.rating = rating;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public int getEpisodes() { return episodes; }
    public void setEpisodes(int episodes) { this.episodes = episodes; }
    
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    
    public String getStudio() { return studio; }
    public void setStudio(String studio) { this.studio = studio; }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }
    
    // Helper methods for JSP
    public String getShortDescription() {
        if (description != null && description.length() > 60) {
            return description.substring(0, 60) + "...";
        }
        return description;
    }
}