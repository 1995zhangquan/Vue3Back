package com.vue.controller;

import com.vue.JwtTokenUtil;
import com.vue.model.UserModel;
import com.vue.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("user")
@ResponseBody
public class UserController {

    @Resource
    private UserService userService;

    @RequestMapping("hello")
    public String hello() {
        return "hello";
    }

    @RequestMapping("login")
    public Map login(String userName, String password, HttpServletRequest request) {
        log.info("用户名：{}，密码：{}", userName, password);
        UserModel userModel = userService.login(userName, password);
        Map<String, Object> dataMap = new HashMap<String, Object>();
        if (null != userModel) {
            String jwtToken = JwtTokenUtil.generateToken(userModel.getId(), userModel.getUserName());
            dataMap.put("err", false);
            dataMap.put("token", jwtToken);
            dataMap.put("data", userModel);
            dataMap.put("msg", "登录成功");
        } else {
            dataMap.put("err", true);
            dataMap.put("msg", "用户名或密码错误");
        }
        return dataMap;
    }

    @RequestMapping("list")
    public List<UserModel> list() {
        return userService.getUserList();
    }

}
