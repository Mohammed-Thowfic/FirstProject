package com.example.FirstProject.service;


import com.example.FirstProject.model.Book;
import com.example.FirstProject.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }

   //Add
   public Book addBook(Book book){
       book.setStatus("AVAILABLE");
       book.setIssuedTo(null);
       return bookRepository.save(book);
   }

   //Get by Id
    public Book getBook(Long id){
       return bookRepository.findById(id).orElse(null);
    }

    //Get all books
    public Collection<Book> getAllBooks(){
       return bookRepository.findAll();
    }

    //update
    public Book updateBook(Long id,Book book){
       if(bookRepository.existsById(id)){
           book.setBookId(id);
           return bookRepository.save(book);
       }
       return null;
    }

    //partial update
    public Book updateBookPartially(Long id,Map<String,String> updates){
       Book book=bookRepository.findById(id).orElse(null);

       if(updates.containsKey("status")){
           book.setStatus(updates.get("status"));
       }
       if(updates.containsKey("issuedTo")){
           book.setIssuedTo(updates.get("issuedTo"));
       }
       return bookRepository.save(book);
    }

    //Delete
    public String deleteBook(Long id){
       if(bookRepository.existsById(id)){
           bookRepository.deleteById(id);
           return "Book removed Successfully";
       }
       return "Book not found";
    }
}
