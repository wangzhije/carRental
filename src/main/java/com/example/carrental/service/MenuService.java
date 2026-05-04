package com.example.carrental.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.carrental.entity.Menu;

import java.util.List;

public interface MenuService extends IService<Menu> {

    List<Menu> getMenuTree();

    List<Menu> getMenuByRoleId(Long roleId);
}