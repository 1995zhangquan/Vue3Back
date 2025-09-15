package com.vue.mapper;

import com.vue.model.UserModel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface UserMapper {

    List<UserModel> findAll();
    UserModel findById(Long id);
    UserModel findByUserName(String userName, String password);
    boolean insert(UserModel userModel);
    boolean update(UserModel userModel);
    boolean deleteById(Long id);
}
