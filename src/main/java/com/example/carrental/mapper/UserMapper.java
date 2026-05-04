package com.example.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.carrental.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}