package com.example.carrental.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.carrental.entity.Menu;
import com.example.carrental.mapper.MenuMapper;
import com.example.carrental.service.MenuService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {

    @Override
    public List<Menu> getMenuTree() {
        LambdaQueryWrapper<Menu> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Menu::getStatus, 1)
                .orderByAsc(Menu::getSortOrder);
        List<Menu> allMenus = list(queryWrapper);

        return buildTree(allMenus, 0L);
    }

    private List<Menu> buildTree(List<Menu> menus, Long parentId) {
        List<Menu> tree = new ArrayList<>();
        Map<Long, List<Menu>> menuMap = menus.stream()
                .filter(m -> m.getParentId().equals(parentId))
                .collect(Collectors.groupingBy(Menu::getParentId));

        for (Menu menu : menus) {
            if (menu.getParentId().equals(parentId)) {
                List<Menu> children = buildTree(menus, menu.getId());
                menu.setChildren(children);
                tree.add(menu);
            }
        }
        return tree;
    }

    @Override
    public List<Menu> getMenuByRoleId(Long roleId) {
        return getBaseMapper().selectMenuByRoleId(roleId);
    }
}