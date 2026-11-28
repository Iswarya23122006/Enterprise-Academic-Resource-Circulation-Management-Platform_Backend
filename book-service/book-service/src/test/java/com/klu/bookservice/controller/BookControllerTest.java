
package com.klu.bookservice.controller;

import com.klu.bookservice.model.Book;
import com.klu.bookservice.repository.BookRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookControllerTest {

    @Autowired
    private BookController bookController;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void testGetAllBooks() {

        List<Book> result = bookController.getAllBooks();

        assertNotNull(result);
    }

    @Test
    void testAddBook() {

        Book book = new Book();

        String uniqueId = UUID.randomUUID().toString();

        book.setTitle("TestBook-" + uniqueId);
        book.setAuthor("Author-" + uniqueId);
        book.setAvailable(true);

        Book result = bookController.addBook(book);

        assertNotNull(result);

        assertTrue(
            bookRepository.findAll()
                .stream()
                .anyMatch(b -> b.getTitle().equals(book.getTitle()))
        );

        bookRepository.delete(result);
    }
}
