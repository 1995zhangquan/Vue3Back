package com.vue.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Data
@Table(name = "USER_MODEL")
public class UserModel {

    @Id
    private Long id;
    @Column(name = "USER_NAME")
    private String userName;
    @Column(name = "PASSWORD")
    private String password;
    @Column(name = "MOBILE")
    private String mobile;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "ADDRESS")
    private String address;
    @Column(name = "SEX")
    private String sex;
    @Column(name = "AGE")
    private String age;
    @Column(name = "CREATE_TIME")
    private Date createTime;

}
