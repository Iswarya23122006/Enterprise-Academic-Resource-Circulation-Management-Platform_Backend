package com.klu.bookservice.controller;

import com.klu.bookservice.model.Book;
import com.klu.bookservice.repository.BookRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book book) {

        Book existingBook = bookRepository.findById(id).orElse(null);

        if (existingBook == null) {
            return null;
        }

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setAvailable(book.isAvailable());

        return bookRepository.save(existingBook);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        if (!bookRepository.existsById(id)) {
            return "Book not found";
        }

        bookRepository.deleteById(id);

        return "Book deleted successfully";
    }
    @GetMapping("/instance")
    public String getInstance(@Value("${server.port}") String port) {
        return "Book Service running on port: " + port;
    }
}