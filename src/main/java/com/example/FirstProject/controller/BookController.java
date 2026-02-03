package com.example.FirstProject.controller;

import com.example.FirstProject.model.Book;
import com.example.FirstProject.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class BookController {

    @Autowired
    private BookService bookService;

    //post
    @PostMapping("/book")
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }

    //Get
    @GetMapping("/book/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.getBook(id);
    }

    @GetMapping("/books")
    public Collection<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    //put
    @PutMapping("/book/{id}")
    public Book updateBook(@PathVariable Long id,@RequestBody Book book){
        return bookService.updateBook(id, book);
    }

    //patch
    @PatchMapping("/book/{id}")
    public Book updateBookPartially(@PathVariable Long id,@RequestBody Map<String,String> updates){
        return bookService.updateBookPartially(id,updates);
    }
    //delete
    @DeleteMapping("/book/{id}")
    public String deleteBook(@PathVariable Long id){
        return bookService.deleteBook(id);
    }
}
