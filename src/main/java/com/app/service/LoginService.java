package com.app.service;

import com.app.model.UserDetails;
import com.app.repository.LoginRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    public static Logger log= LoggerFactory.getLogger(LoginService.class);
    @Autowired
    LoginRepository loginRepository;

    public Optional<UserDetails> authenticateUser(String emailId, String password) {

        log.info("Authenticaticating User {}",emailId);

        return loginRepository.findByEmailIdAndPassword(emailId,password);

    }
}
