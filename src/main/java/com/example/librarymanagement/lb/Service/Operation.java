package com.example.librarymanagement.lb.Service;

import com.example.librarymanagement.lb.Entity.BookEntity;
import com.example.librarymanagement.lb.Entity.BookIssueEntity;
import com.example.librarymanagement.lb.Entity.UserEntity;
import com.example.librarymanagement.lb.repo.BookIssueRepo;
import com.example.librarymanagement.lb.repo.BooksRepo;
import com.example.librarymanagement.lb.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class Operation {

    @Autowired
    private BooksRepo booksRepo;

    @Autowired
    private UserRepo userRepo;


    @Autowired
    private BookIssueRepo bookIssueRepo;

    public String bookIssue(String userId, String bookId) {
        Optional<UserEntity> userOpt = userRepo.findById(userId);
        Optional<BookEntity> bookOpt = booksRepo.findById(bookId);
        if (!userOpt.isPresent()) {
            return "User  not found.";
        }

        if (!bookOpt.isPresent()) {
            return "Book not found.";
        }

        UserEntity user = userOpt.get();
        BookEntity book = bookOpt.get();

        if (book.getNum() <= 0) {
            return "Book is not available for issuing.";
        }

        BookIssueEntity bookIssue = new BookIssueEntity();
        bookIssue.setLocalDate(LocalDate.now());
        bookIssue.setBook(book);
        BookIssueEntity savedBookIssue = bookIssueRepo.save(bookIssue);

        user.getBookIssue().add(savedBookIssue);
        user.setIssNum(user.getIssNum()+1);
        userRepo.save(user);

        book.setNum(book.getNum() - 1);
        booksRepo.save(book);

        return "Book issued successfully to user: " + user.getName();
    }

    public String bookReturn(String userId, String bookIssueId) {
        Optional<UserEntity> userOpt = userRepo.findById(userId);
        Optional<BookIssueEntity> bookIssueOpt = bookIssueRepo.findById(bookIssueId);

        if (!userOpt.isPresent()) {
            return "User not found.";
        }

        if (!bookIssueOpt.isPresent()) {
            return "Book issue record not found.";
        }

        UserEntity user = userOpt.get();
        BookIssueEntity bookIssue = bookIssueOpt.get();
        BookEntity book = bookIssue.getBook();

        boolean bookBelongsToUser = user.getBookIssue().stream()
                .anyMatch(issue -> issue.getIsid().equals(bookIssueId));

        if (!bookBelongsToUser) {
            return "This book was not issued to the specified user.";
        }

        user.getBookIssue().removeIf(issue -> issue.getIsid().equals(bookIssueId));
        user.setIssNum(user.getIssNum()-1);
        userRepo.save(user);

        bookIssueRepo.deleteById(bookIssueId);

        book.setNum(book.getNum() + 1);
        booksRepo.save(book);

        return "Book returned successfully by user: " + user.getName() + ". Book title: " + book.getTitle();
    }
}
