package com.example.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.carrental.entity.Menu;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MenuMapper extends BaseMapper<Menu> {

    List<Menu> selectMenuByRoleId(Long roleId);
}