package com.vue.privoder;

import com.vue.model.UserModel;

public class UserModelSqlProvider {

    public String getUserList() {
        return "select * from user_model";
    }

    public String getByUserNamePassword(String userName, String password) {
        return "select * from user_model where userName = '" + userName + "' and password = '" + password + "'";
    }

}
