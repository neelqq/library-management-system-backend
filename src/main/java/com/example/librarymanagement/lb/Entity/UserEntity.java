package com.example.librarymanagement.lb.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "user")
public class UserEntity {
    @Id
    private String id;
    private String name;
    private int issNum=0;
    @DBRef
    private List<BookIssueEntity> bookIssue = new ArrayList<>();
}
