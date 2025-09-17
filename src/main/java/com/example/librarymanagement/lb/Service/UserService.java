package com.example.librarymanagement.lb.Service;

import com.example.librarymanagement.lb.Entity.UserEntity;
import com.example.librarymanagement.lb.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    public List<UserEntity> findAll(){
        return userRepo.findAll();
    }
    public UserEntity findById(String id){
        Optional<UserEntity> user=userRepo.findById(id);
        return user.orElse(null);
    }

    public UserEntity addData(UserEntity data){
        return userRepo.save(data);
    }

    public boolean deleteById(String id){
        if(userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }

}
