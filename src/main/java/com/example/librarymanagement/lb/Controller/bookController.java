package com.example.librarymanagement.lb.Controller;

import com.example.librarymanagement.lb.Entity.BookEntity;
import com.example.librarymanagement.lb.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class bookController {
    @Autowired
    private BookService bookService;

    @CrossOrigin
    @GetMapping
    public ResponseEntity<List<BookEntity>> findAllBooks(){
        List<BookEntity> books=bookService.findAll();
        if(!books.isEmpty()){
            return new ResponseEntity<>(books, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/test")
        public String test(){
            return "hii neel";
        }
    @CrossOrigin
    @PostMapping
    public ResponseEntity<?> saveBooks(@RequestBody BookEntity data){
        BookEntity book=bookService.saveBooks(data);
        return new ResponseEntity<>(book, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable String id){
        BookEntity book=bookService.findById(id);
        if(book==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(book,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(
            @PathVariable String id,@RequestBody BookEntity book){
        BookEntity bookEntity=bookService.findById(id);
        if(bookEntity==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        if(book.getId()!=null && !book.getId().isEmpty()) {
            bookEntity.setId(book.getId());
        }
        if(book.getTitle()!=null && !book.getTitle().isEmpty()) {
            bookEntity.setTitle(book.getTitle());
        }
        if(book.getAuthor()!=null && !book.getAuthor().isEmpty()) {
            bookEntity.setAuthor(book.getAuthor());
        }
        if(book.getCategory()!=null && !book.getCategory().isEmpty()) {
            bookEntity.setCategory(book.getCategory());
        }
        if(book.getDescription()!=null && !book.getDescription().isEmpty()) {
            bookEntity.setDescription(book.getDescription());
        }
        if(book.getNum() >= 0) {
            bookEntity.setNum(book.getNum());
        }
        BookEntity updateBook=bookService.saveBooks(bookEntity);
        return new ResponseEntity<>(updateBook,HttpStatus.OK);
    }
    @CrossOrigin
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable String id){
        boolean book=bookService.deleteBookById(id);
        if(!book){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
