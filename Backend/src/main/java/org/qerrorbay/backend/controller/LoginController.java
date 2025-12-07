package org.qerrorbay.backend.controller;

import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.pojo.Result;
import org.qerrorbay.backend.pojo.User;
import org.qerrorbay.backend.sevice.LoginServiceImpl;
import org.qerrorbay.backend.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
public class LoginController {
    // 前端发送请求，controller接受前端发送的处理请求
    // 自动注入实现类对象到这接口里面
    @Autowired
    private LoginServiceImpl LoginService; //调用接口
    @PostMapping("/login")
public Result login(@RequestBody User user) {
    log.info("用户登录：{}", user);
    User loginUser = LoginService.getUser(user.getPhoneId());
    if (loginUser == null) {
        return Result.error("用户不存在");
    }

    if (!loginUser.getPassword().equals(user.getPassword())) {
        return Result.error("密码错误");
    }
        Map<String,Object> dataMap = new HashMap<>();
        dataMap.put("id", user.getPhoneId());
        dataMap.put("username", user.getUsername());

        String jwt = JwtUtils.generateJwt(dataMap);
        System.out.println("token"+jwt);
        loginUser.setToken(jwt);// 将jwt生成的token返回给前端

        return Result.success(loginUser);
}


    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        log.info("用户注册：{}", user);
        LoginService.addUser(user);
        return Result.success("注册成功");
    }


}
