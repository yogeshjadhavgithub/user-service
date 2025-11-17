package com.app.service;

import com.app.model.UserDetails;
import com.app.repository.UsersProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersProfileService {

    @Autowired
    UsersProfileRepository usersProfileRepository;

    public List<UserDetails> getAllUsers() {

        return usersProfileRepository.findAll();
    }

    public List<UserDetails> getAllUsersByEmailId(String emailId) {

        return usersProfileRepository.findAllByEmailId(emailId);
    }
    public List<UserDetails> getAllUsersByAge(int age) {

        return usersProfileRepository.findAllByAge(age);
    }

    public List<UserDetails> getAllUsersByPageable(int pageno, int pagesize){
        Pageable pageable = PageRequest.of(pageno,pagesize);
        Page<UserDetails> userDetailsPage= usersProfileRepository.findAll(pageable);
        return userDetailsPage.getContent();
    }
}
