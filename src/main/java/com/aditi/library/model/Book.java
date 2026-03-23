package com.aditi.library.model;
import jakarta.persistence.*;

@Entity@Table(name="book")
public class Book {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="bookid")
    private Integer bookId;
    @Column(name="title")
    private String title;
    @Column(name="authorid")
    private Integer authorId;
    @Column(name="genre")
    private String genre;
    @Column(name="agerating")
    private Integer ageRating;
    @Column(name="available")
    private Boolean available;
    @Column(name = "coverurl")
    private String coverUrl;
    @Column(name = "description")
    private String description;

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }

    public Integer getBookId(){
        return bookId;
    }

    public void setBookId(Integer bookId){
        this.bookId=bookId;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public Integer getAuthorId(){
        return authorId;
    }

    public void setAuthorId(Integer authorId){
        this.authorId=authorId;
    }

    public String getGenre(){
        return genre;
    }

    public void setGenre(String genre){
        this.genre=genre;
    }

    public Integer getAgeRating(){
        return ageRating;
    }

    public void setAgeRating(Integer ageRating){
        this.ageRating=ageRating;
    }

    public Boolean getAvailable(){
        return available;
    }

    public void setAvailable(Boolean available){
        this.available=available;
    }

    public String getCoverUrl(){
        return coverUrl;
    }
    public void setCoverUrl(String coverUrl){
        this.coverUrl = coverUrl;
    }
}
