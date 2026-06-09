package com.devesh.product.service.impl;

import com.devesh.product.Repository.RoleDao;
import com.devesh.product.Repository.UserRepository;
import com.devesh.product.dto.Req.UserReq;
import com.devesh.product.dto.Res.UserRes;
import com.devesh.product.dto.customRes.MainRes;
import com.devesh.product.entity.Role;
import com.devesh.product.entity.User;
import com.devesh.product.service.UserService;
import lombok.Builder;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleDao roleDao;
    
    @Override
    public MainRes createUser(UserReq userReq) {

        MainRes mainRes=new MainRes();
        try
        {

            System.out.println(" user called ");
            User user=new User();
            BeanUtils.copyProperties(userReq,user);
            user.setStatus("Active");
            user.setJoinDate(LocalDate.now());
            Role role=new Role();

            Set<Role> roles=new HashSet<>();
            roles.add(roleDao.findByName("ROLE_USER"));
            user.setRoles(roles);

            userRepository.save(user);

            mainRes.setResponceCode("201");
            mainRes.setMessage(" Register Succesfully ");
            mainRes.setTimeStamp(LocalDateTime.now());

        }catch (Exception e)
        {
            mainRes.setMessage(e.getMessage());
            mainRes.setTimeStamp(LocalDateTime.now());
            mainRes.setResponceCode("400");
        }
        return mainRes;
    }

    @Override
    public List<User> getUsers() {

        List<User> users=new ArrayList<>();
        users=userRepository.getAllUsers();
        return users;
    }

    @Override
    public MainRes updateUser(UserReq userReq) {

        MainRes mainRes=new MainRes();

        try
        {

            User user=new User();
            Optional<User> usero=userRepository.getsById(userReq.getId());
            if(usero.isPresent())
            {
                BeanUtils.copyProperties(usero,user);
            }
            BeanUtils.copyProperties(userReq,user);

            userRepository.save(user);

            mainRes.setTimeStamp(LocalDateTime.now());
            mainRes.setMessage(" Update Successfully ");
            mainRes.setResponceCode("200");

        }catch (Exception e)
        {
            mainRes.setTimeStamp(LocalDateTime.now());
            mainRes.setMessage(e.getMessage());
            mainRes.setResponceCode("400");
        }

        return mainRes;
    }

    @Override
    public UserRes getById(int id) {
        UserRes userRes=new UserRes();
        userRes=userRepository.getusById(id).orElseThrow(()-> new RuntimeException(" User Not Found id ="+id));
        return userRes;
    }

}
