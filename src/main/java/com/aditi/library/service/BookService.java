package com.aditi.library.service;
import com.aditi.library.model.Book;
import com.aditi.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public Optional<Book> getBookById(Integer id){
        return bookRepository.findById(id);
    }
    public List<Book> searchByTitle(String title){
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
    public List<Book> searchByGenre(String genre){
        return bookRepository.findByGenreIgnoreCase(genre);
    }
    public List<Book> searchByMaxAge(Integer age){
        return bookRepository.findByAgeRatingLessThanEqual(age);
    }
    public List<Book> searchByMinAge(Integer age){
        return bookRepository.findByAgeRatingGreaterThanEqual(age);
    }
    public List<Book> getAvailableBooks(){
        return bookRepository.findByAvailable(true);
    }
    public Book saveBook(Book book){
        return bookRepository.save(book);
    }

    public List<Book> searchBooks(String title, String genre, Integer maxAge, String author) {
        return bookRepository.searchBooks(title, genre, maxAge, author);
    }
}
