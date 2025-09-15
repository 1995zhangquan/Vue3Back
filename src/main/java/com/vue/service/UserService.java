package com.vue.service;

import com.vue.mapper.UserMapper;
import com.vue.model.UserModel;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;


@Service
public class UserService {

    @Resource
    private UserMapper userMapper;


    public UserModel login(String userName, String password) {
        return userMapper.findByUserName(userName, password);
    }
}
