package com.vue.mapper;

import com.vue.model.UserModel;
import com.vue.privoder.UserModelSqlProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.SelectProvider;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface UserMapper {

    @SelectProvider(type = UserModelSqlProvider.class, method = "getByUserNamePassword")
    public UserModel login(String userName, String password);

    @SelectProvider(type = UserModelSqlProvider.class, method = "getUserList")
    public List<UserModel> getUserList();
}
