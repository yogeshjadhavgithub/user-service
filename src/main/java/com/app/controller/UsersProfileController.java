package com.app.controller;

import com.app.model.UserDetails;
import com.app.service.UsersProfileService;
import org.apache.catalina.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class UsersProfileController {
    @Autowired
    UsersProfileService usersProfileService;
    public static Logger log= LoggerFactory.getLogger(UsersProfileController.class);

    //using pagination
    @GetMapping("/getdatabypage")
    public ResponseEntity<List<UserDetails>> getAllUsersByPageable(@RequestParam(defaultValue = "0") int pageno, @RequestParam(defaultValue = "3") int pagesize){
        System.out.println(pageno+"........."+pagesize);
       List<UserDetails> list= usersProfileService.getAllUsersByPageable(pageno,pagesize);

        if (list!=null) {
            log.info("Fetched all users service data {}", list);
            return ResponseEntity.ok(list);
        }else {
            log.info("list is empty..! No user found..! {}", list);
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<User> search(@RequestParam String search){
        System.out.println("search called..!: "+search);
        return null;
    }


    @GetMapping("/all")
    public ResponseEntity<List<UserDetails>> getAllUsers(){
        List<UserDetails> list = usersProfileService.getAllUsers();

        if (list!=null) {
            log.info("Fetched all users service data {}", list);
            return ResponseEntity.ok(list);
        }else {
            log.info("list is empty..! No user found..! {}", list);
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/emailId{emailId}")
    public ResponseEntity<List<UserDetails>> getAllUsersByEmailId(@PathVariable String emailId){
        List<UserDetails> list = usersProfileService.getAllUsersByEmailId(emailId);

        if (list!=null) {
            log.info("Fetched all users service data {}", list);
            return ResponseEntity.ok(list);
        }else {
            log.info("list is empty..! No user found..! {}", list);
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/byAge{age}")
    public ResponseEntity<List<UserDetails>> getAllUsersByAge(@PathVariable int age){
        List<UserDetails> list = usersProfileService.getAllUsersByAge(age);

        if (list!=null) {
            log.info("Fetched all users service data {}", list);
            return ResponseEntity.ok(list);
        }else {
            log.info("list is empty..! No user found..! {}", list);
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/getallorder")
    public ResponseEntity<List<UserDetails>> getAllOrders(){
        RestTemplate restTemplate =new RestTemplate();
        ResponseEntity<List> responseEntity= restTemplate.getForEntity("http://localhost:8080/api/order/getAllOrder",List.class);
        List list =responseEntity.getBody();

        if (list!=null) {
            log.info("Fetched all users service data {}", list);
            return ResponseEntity.ok(list);
        }else {
            log.info("list is empty..! No user found..! {}", list);
            return ResponseEntity.notFound().build();
        }
    }
}
