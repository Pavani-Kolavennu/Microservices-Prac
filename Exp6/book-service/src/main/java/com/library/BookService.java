package com.library;




import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book addBook(Book book) {
        if (repository.existsByIsbn(book.getIsbn())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "ISBN already exists");
        }

        return repository.save(book);
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Book not found"));
    }

    public Book updateBook(Long id, Book newBook) {
        Book book = getBookById(id);

        if (repository.existsByIsbn(newBook.getIsbn())
                && !book.getIsbn().equals(newBook.getIsbn())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "ISBN already exists");
        }

        book.setTitle(newBook.getTitle());
        book.setAuthor(newBook.getAuthor());
        book.setIsbn(newBook.getIsbn());

        return repository.save(book);
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        repository.delete(book);
    }
}