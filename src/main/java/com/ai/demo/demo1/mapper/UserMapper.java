package com.ai.demo.demo1.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.ai.demo.demo1.VO.User;

@Mapper
public interface UserMapper {
    int insertUser(User user);

    User getByUserNameAndPassword(User user);
}