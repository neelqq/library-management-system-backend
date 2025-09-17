package com.example.librarymanagement.lb.repo;

import com.example.librarymanagement.lb.Entity.BookIssueEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookIssueRepo extends MongoRepository<BookIssueEntity,String> {
}
