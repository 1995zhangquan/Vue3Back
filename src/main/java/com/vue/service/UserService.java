package com.vue.service;

import com.vue.mapper.UserMapper;
import com.vue.model.UserModel;
import com.vue.privoder.UserModelSqlProvider;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectProvider;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service
public class UserService {

    @Resource
    private UserMapper userMapper;


    public UserModel login(String userName, String password) {
        return userMapper.login(userName, password);
    }

    public List<UserModel> getUserList() {
        return userMapper.getUserList();
    }

}
