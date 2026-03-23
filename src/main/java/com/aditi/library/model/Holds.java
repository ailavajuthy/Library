package com.aditi.library.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "holds")
public class Holds {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "holdid")
    private Integer holdId;

    @Column(name = "bookid")
    private Integer bookId;

    @Column(name = "userid")
    private Integer userId;

    @Column(name = "holddate")
    private LocalDate holdDate;

    @Column(name = "status")
    private String status;

    public Integer getHoldId(){
        return holdId;
    }
    public void setHoldId(Integer holdId){
        this.holdId=holdId;
    }

    public Integer getBookId(){
        return bookId;
    }
    public void setBookId(Integer bookId){
        this.bookId=bookId;
    }

    public Integer getUserId(){
        return userId;
    }
    public void setUserId(Integer userId){
        this.userId=userId;
    }

    public LocalDate getHoldDate(){
        return holdDate;
    }
    public void setHoldDate(LocalDate holdDate){
        this.holdDate=holdDate;
    }

    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
}
