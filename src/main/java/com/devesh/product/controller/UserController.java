package com.devesh.product.controller;

import com.devesh.product.dto.Req.UserReq;
import com.devesh.product.dto.Res.UserRes;
import com.devesh.product.dto.customRes.MainRes;
import com.devesh.product.entity.User;
import com.devesh.product.service.UserService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<MainRes> RegisterUser(@RequestBody UserReq userReq)
    {
        System.out.println(" called ");
        MainRes mainRes = userService.createUser(userReq);
        return new ResponseEntity<>(mainRes, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/update")
    public ResponseEntity<MainRes> updateUser(@RequestBody UserReq userReq){
        MainRes mainRes=userService.updateUser(userReq);
        return new ResponseEntity<>(mainRes,HttpStatus.OK);
    }


    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    @GetMapping("/getAll")
    public ResponseEntity<List<User>> getAllUsers()
    {
        List<User> users=new ArrayList<User>();
        users=userService.getUsers();
        return new ResponseEntity<>(users,HttpStatus.OK);
    }

//    @PreAuthorize("hasRole('ROLE_USER)")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    @GetMapping("/getById/{id}")
    public ResponseEntity<UserRes> getById(@PathVariable("id") int id)
    {
        UserRes user=userService.getById(id);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

}
