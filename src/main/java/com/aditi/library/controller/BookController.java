package com.aditi.library.controller;
import com.aditi.library.model.Book;
import com.aditi.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "*")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/search/title")
    public List<Book> searchByTitle(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }

    @GetMapping("/search/genre")
    public List<Book> searchByGenre(@RequestParam String genre) {
        return bookService.searchByGenre(genre);
    }

    @GetMapping("/search/maxage")
    public List<Book> searchByMaxAge(@RequestParam Integer age) {
        return bookService.searchByMaxAge(age);
    }

    @GetMapping("/search/minage")
    public List<Book> searchByMinAge(@RequestParam Integer age) {
        return bookService.searchByMinAge(age);
    }

    @GetMapping("/available")
    public List<Book> getAvailableBooks() {
        return bookService.getAvailableBooks();
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    @GetMapping("/search")
    public List<Book> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) String author) {
        return bookService.searchBooks(title, genre, maxAge, author);
    }

}