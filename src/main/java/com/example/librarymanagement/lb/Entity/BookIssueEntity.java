package com.example.librarymanagement.lb.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Document(collection = "bookIssue")
public class BookIssueEntity {

    @Id
    private String isid;
    private LocalDate localDate;
    @DBRef
    private BookEntity book;
}
