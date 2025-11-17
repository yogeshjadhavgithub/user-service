package com.app.service;

import com.app.UserServiceApplication;
import com.app.model.UserDetails;
import com.app.repository.RegisterRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RegisterService {

    @Autowired
    RegisterRepository registerRepository;
    public static Logger log = LoggerFactory.getLogger(UserServiceApplication.class);

    public UserDetails registerUser(UserDetails userDetails){
       /* for (Contact contact : userDetails.getContact()) {
            contact.setUserDetails(userDetails);
        }*/

        log.info("User being inserted post validatation in : {} with payload details {}","RegisterService",userDetails);
        return registerRepository.save(userDetails);

    }

    @Transactional
    public int deleteUser(String emailId) {

        return registerRepository.deleteByEmailId(emailId);
    }
}
