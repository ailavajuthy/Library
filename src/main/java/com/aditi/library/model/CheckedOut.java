package com.aditi.library.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "checked_out")
public class CheckedOut {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "checkoutid")
    private Integer checkoutId;

    @Column(name = "bookid")
    private Integer bookId;

    @Column(name = "userid")
    private Integer userId;

    @Column(name = "checkoutdate")
    private LocalDate checkoutDate;

    @Column(name = "returned")
    private Boolean returned;

    public Integer getCheckoutId(){
        return checkoutId;
    }
    public void setCheckoutId(Integer checkoutId){
        this.checkoutId=checkoutId;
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

    public LocalDate getCheckoutDate(){
        return checkoutDate;
    }
    public void setCheckoutDate(LocalDate checkoutDate){
        this.checkoutDate=checkoutDate;
    }

    public Boolean getReturned(){
        return returned;
    }
    public void setReturned(Boolean returned){
        this.returned=returned;
    }

    public LocalDate getDueDate(){
        return checkoutDate.plusDays(14);
    }

}
