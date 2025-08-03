package com.ms.User.Service.controllers;

import com.ms.User.Service.entities.User;
import com.ms.User.Service.repositories.UserRepository;
import com.ms.User.Service.services.UserService;
import com.ms.User.Service.services.UserServiceImpl;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(value = "CRUD Rest APIs for Post resources")
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepo;




    @RateLimiter(name = "getMessageRateLimit", fallbackMethod = "getUserByIdFallBack")
    @GetMapping(value="/getuserbyid/{userId}",headers = "API-VERSION=V1")
    public ResponseEntity<User> getUserByUserId(@PathVariable String userId){
        User user=userService.getUserByUserid(userId);
        return new ResponseEntity<User>(user,HttpStatus.FOUND);
    }

    public ResponseEntity<String> getUserByIdFallBack(RequestNotPermitted e){
        return  ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body("Too many requests please try after 5 seconds");
    }

    @PostMapping(value = "/adduser")
    @ApiOperation(value = "Create a new user")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "user", value = "The user to create", required = true, dataType = "User")
    })
    public ResponseEntity<User> saveUser(@Valid @RequestBody User user){
        User user1=userService.saveUser(user);
        return new ResponseEntity<User>(user1, HttpStatus.CREATED);
    }

    @GetMapping("/getallusers")
    @Retry(name = "getAllUsersRetry",fallbackMethod = "getAllUsersRetryFallBack")
    public ResponseEntity<List<User>> getAllUsers(){
        System.out.println("Into getAllUsers ");
       // List<User> userList=userService.getAllUsers();

        List<User> userList=userRepo.findByEmailAndNameStartsWith("user1@gmail.com","s");
        return new ResponseEntity<List<User>>(userList,HttpStatus.FOUND);

    }

    public ResponseEntity<String> getAllUsersRetryFallBack(Exception e){
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Serice unavilable please try after sometimes");
    }

    @GetMapping("/getuserbyemail/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email){
        User user=userService.getUserByEmail(email);

        return new ResponseEntity<User>(user,HttpStatus.FOUND);

    }





}
