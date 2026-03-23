package com.aditi.library.service;
import com.aditi.library.model.Book;
import com.aditi.library.model.Holds;
import com.aditi.library.repository.BookRepository;
import com.aditi.library.repository.HoldsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HoldsService {
    @Autowired
    private HoldsRepository holdsRepository;

    @Autowired
    private BookRepository bookRepository;

    public List<Holds> getActiveHoldsByUser(Integer userId) {
        List<Holds> waiting=holdsRepository.findByUserIdAndStatus(userId, "waiting");
        List<Holds> ready=holdsRepository.findByUserIdAndStatus(userId, "ready");
        waiting.addAll(ready);
        return waiting;
    }

    public String placeHold(Integer userId, Integer bookId){
        Optional<Book> optionalBook=bookRepository.findById(bookId);
        if(optionalBook.isEmpty()) return "Book not found";
        Holds hold=new Holds();
        hold.setUserId(userId);
        hold.setBookId(bookId);
        hold.setHoldDate(LocalDate.now());
        hold.setStatus("waiting");
        holdsRepository.save(hold);
        return "Hold placed!";
    }

    public String cancelHold(Integer holdId){
        Optional<Holds> optional=holdsRepository.findById(holdId);
        if(optional.isEmpty()) return "Hold not found";
        Holds hold = optional.get();
        hold.setStatus("cancelled");
        holdsRepository.save(hold);
        return "Hold cancelled";
    }
    public List<Holds> getAllHolds() {
        return holdsRepository.findAll();
    }
}
