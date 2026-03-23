package com.aditi.library.model;
import jakarta.persistence.*;

@Entity
@Table(name="author")

public class Author {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="authorid")
    private Integer authorId;

    @Column(name="name")
    private String name;

    public Integer getAuthorId(){
        return authorId;
    }
    public void setAuthorId(Integer authorId){
        this.authorId=authorId;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }

}
