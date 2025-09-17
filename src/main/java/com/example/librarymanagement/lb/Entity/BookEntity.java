package com.example.librarymanagement.lb.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Data
@Document(collection = "Books")
public class BookEntity {

    @Id
    private String id;

    private String title;
    private String author;
    private String category;
    private String description;
    private int num=0;
}
