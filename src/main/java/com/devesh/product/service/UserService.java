package com.devesh.product.service;

import com.devesh.product.dto.Req.UserReq;
import com.devesh.product.dto.Res.UserRes;
import com.devesh.product.dto.customRes.MainRes;
import com.devesh.product.entity.User;

import java.util.List;

public interface UserService {
    MainRes createUser(UserReq userReq);

    List<User> getUsers();

    MainRes updateUser(UserReq userReq);

    UserRes getById(int id);
}
