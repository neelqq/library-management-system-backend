package com.example.librarymanagement.lb.Controller;

import com.example.librarymanagement.lb.Service.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin
@RestController
@RequestMapping("/ope")
public class OperationController {

    @Autowired
    private Operation operation;
    @GetMapping("/test")
    public String TestCon(){
        return "hii neel";
    }


    @PostMapping("/issue/{userId}/{bookId}")
    public ResponseEntity<String> bookIssue(
            @PathVariable String userId, @PathVariable String bookId) {
        String responseMessage = operation.bookIssue(userId, bookId);
        if (responseMessage.startsWith("Book issued successfully")) {

            return new ResponseEntity<>(responseMessage, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(responseMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/return/{userId}/{bookIssueId}")
    public ResponseEntity<String> bookReturn(
            @PathVariable String userId, @PathVariable String bookIssueId) {
        String responseMessage = operation.bookReturn(userId, bookIssueId);
        if (responseMessage.startsWith("Book returned successfully")) {
            return new ResponseEntity<>(responseMessage, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(responseMessage, HttpStatus.BAD_REQUEST);
        }
    }
}
