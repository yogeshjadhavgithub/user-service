package com.app.controller;

import com.app.model.UserDetails;
import com.app.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class RegisterController {

    @Autowired
    RegisterService registerService;

    //@PostMapping("/user")
    @RequestMapping(path ="/register",method = {RequestMethod.POST},consumes = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<UserDetails> registerUser(@RequestBody UserDetails userDetails){
        //System.out.println("called..!");
        UserDetails user= registerService.registerUser(userDetails);
        System.out.println(user);
        if(user !=null)
            return new ResponseEntity(HttpStatus.OK);
        else
            return new ResponseEntity(HttpStatus.BAD_REQUEST);

    }
    @DeleteMapping("/delete/{emailId}")
    public ResponseEntity<String> deleteUser(@PathVariable String emailId){

        System.out.println("called.."+emailId);
        int deletedrows=registerService.deleteUser(emailId);
        if (deletedrows>0)
            return new ResponseEntity<String>("User deleted..!",HttpStatus.OK);
        else
            return new ResponseEntity<String>("User not deleted..!",HttpStatus.BAD_REQUEST);

    }

}
