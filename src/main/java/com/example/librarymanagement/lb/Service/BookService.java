package com.example.librarymanagement.lb.Service;

import com.example.librarymanagement.lb.Entity.BookEntity;
import com.example.librarymanagement.lb.repo.BooksRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BooksRepo booksRepo;

    public List<BookEntity> findAll(){
        return booksRepo.findAll();
    }

    public BookEntity saveBooks(BookEntity book){
        return booksRepo.save(book);
    }

    public BookEntity findById(String id){
        Optional<BookEntity> book=booksRepo.findById(id);
        return book.orElse(null);
    }

    public boolean deleteBookById(String id)
    {
        if(booksRepo.existsById(id)){
            booksRepo.deleteById(id);
            return true;
        }
        return false;
    }



}
