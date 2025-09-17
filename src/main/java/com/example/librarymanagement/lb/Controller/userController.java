package com.example.librarymanagement.lb.Controller;

import com.example.librarymanagement.lb.Entity.UserEntity;
import com.example.librarymanagement.lb.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class userController {
    @Autowired
    private UserService userService;

    @GetMapping("/test")
    public String TestCon(){
        return "call";
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>> findAll(){
        List<UserEntity> userlist = userService.findAll();
        if(!userlist.isEmpty()){
            return new ResponseEntity<>(userlist, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<UserEntity> addUser(@RequestBody UserEntity data) {
        UserEntity savedUser = userService.addData(data);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserEntity> updateById(
            @PathVariable String id,@RequestBody UserEntity data)
    {
        UserEntity user=userService.findById(id);
        if(user==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        if(data.getName() != null && !data.getName().isEmpty()){
            user.setName(data.getName());
        }
        UserEntity updateUser=userService.addData(user);
        return new ResponseEntity<>(updateUser,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> DeleteById(@PathVariable String id){
        UserEntity user=userService.findById(id);
        if(user==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
