package com.ai.demo.demo1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ai.demo.demo1.VO.Response;
import com.ai.demo.demo1.VO.User;
import com.ai.demo.demo1.service.UserService;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("user/insert")
    public Response insertUser(@RequestBody User user) {
        int result = userService.insertUser(user);
        return Response.success(result);
    }

    @PostMapping("user/getByUserNameAndPassword")
    public Response getByUserNameAndPassword(@RequestBody User user) {
        User result = userService.getByUserNameAndPassword(user);
        return Response.success(result);
    }
}
