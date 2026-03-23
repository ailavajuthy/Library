package com.aditi.library.service;
import com.aditi.library.model.Book;
import com.aditi.library.model.CheckedOut;
import com.aditi.library.repository.BookRepository;
import com.aditi.library.repository.HoldsRepository;
import com.aditi.library.repository.CheckedOutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import com.aditi.library.model.Holds;
import java.util.List;
import java.util.Optional;

@Service
public class CheckedOutService {
    @Autowired
    private CheckedOutRepository checkedOutRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private HoldsRepository holdsRepository;

    public List<CheckedOut> getCheckoutsByUser(Integer userId){
        return checkedOutRepository.findByUserIdAndReturned(userId, false);
    }

    public String checkoutBook(Integer userId, Integer bookId){
        Optional<Book> optionalBook=bookRepository.findById(bookId);
        if(optionalBook.isEmpty()) return "Book not found";
        Book book=optionalBook.get();
        List<Holds> readyHolds = holdsRepository.findByBookIdAndStatus(bookId, "ready");
        boolean userHasReadyHold = readyHolds.stream().anyMatch(h -> h.getUserId().equals(userId));
        if(!book.getAvailable()&&!userHasReadyHold) return "Book is not available";
        CheckedOut checkout = new CheckedOut();
        checkout.setUserId(userId);
        checkout.setBookId(bookId);
        checkout.setCheckoutDate(LocalDate.now());
        checkout.setReturned(false);
        checkedOutRepository.save(checkout);
        book.setAvailable(false);
        bookRepository.save(book);
        if (userHasReadyHold) {
            readyHolds.stream()
                    .filter(h -> h.getUserId().equals(userId))
                    .findFirst()
                    .ifPresent(h -> {
                        h.setStatus("fulfilled");
                        holdsRepository.save(h);
                    });
        }
        return "Checked out!";
    }

    public String returnBook(Integer checkoutId){
        Optional<CheckedOut> optional=checkedOutRepository.findById(checkoutId);
        if(optional.isEmpty()) return "Checkout not found.";
        CheckedOut checkout=optional.get();
        checkout.setReturned(true);
        checkedOutRepository.save(checkout);
        Optional<Book> optionalBook=bookRepository.findById(checkout.getBookId());
        if(optionalBook.isPresent()){
            Book book=optionalBook.get();
            book.setAvailable(true);
            bookRepository.save(book);
            List<Holds> waitlist=holdsRepository.findByBookIdAndStatus(checkout.getBookId(), "waiting");
            if(!waitlist.isEmpty()){
                Holds nextHold = waitlist.get(0);
                nextHold.setStatus("ready");
                holdsRepository.save(nextHold);
                book.setAvailable(false);
                bookRepository.save(book);
            }
        }
        return "Returned!";
    }

    public List<CheckedOut> getAllCheckouts(){
        return checkedOutRepository.findAll();
    }
}
