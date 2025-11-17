package com.app.controller;

import com.app.model.Authentication;
import com.app.model.UserDetails;
import com.app.service.LoginService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/login/")
public class LoginController {

    @Autowired
    LoginService loginService;
    public static Logger log= LoggerFactory.getLogger(LoginController.class);

    @PostMapping("/authenticate")
    public ResponseEntity<UserDetails> authenticateUser(@RequestBody Authentication authentication){
        System.out.println("called..!");
        System.out.println(authentication.getEmailId());
        System.out.println(authentication.getPassword());
       Optional<UserDetails> userDetails= loginService.authenticateUser(authentication.getEmailId(),authentication.getPassword());

       if(userDetails !=null) {
           log.info("User {} authenticated successfully..!", authentication.getEmailId());
           //return new ResponseEntity(userDetails, HttpStatus.OK);
           return new ResponseEntity(userDetails, HttpStatus.OK);

       } else{
            log.info("User {} is unable to authenticate ..!", authentication.getEmailId());
            return new ResponseEntity("User is unable to authenticate ..!",HttpStatus.BAD_REQUEST);
        }
    }
   // @RequestMapping(path ="/test",method = {RequestMethod.GET, RequestMethod.POST},consumes = {MediaType.APPLICATION_XML_VALUE})
    public String test(){

        return "test method..!";
    }

}
