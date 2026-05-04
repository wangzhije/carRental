package com.example.carrental.controller;

import com.example.carrental.common.Result;
import com.example.carrental.entity.Menu;
import com.example.carrental.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/menus")
@Tag(name = "菜单管理", description = "菜单增删改查接口")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    @Operation(summary = "查询所有菜单")
    public Result<List<Menu>> list() {
        List<Menu> menus = menuService.list();
        return Result.success(menus);
    }

    @GetMapping("/tree")
    @Operation(summary = "获取菜单树")
    public Result<List<Menu>> getTree() {
        List<Menu> menuTree = menuService.getMenuTree();
        return Result.success(menuTree);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询菜单")
    public Result<Menu> getById(@PathVariable Long id) {
        Menu menu = menuService.getById(id);
        if (menu == null) {
            return Result.error(404, "菜单不存在");
        }
        return Result.success(menu);
    }

    @PostMapping
    @Operation(summary = "创建菜单")
    public Result<Menu> create(@RequestBody Menu menu) {
        menu.setCreateTime(LocalDateTime.now());
        menu.setUpdateTime(LocalDateTime.now());
        menuService.save(menu);
        return Result.success("菜单创建成功", menu);
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新菜单")
    public Result<Menu> update(@PathVariable Long id, @RequestBody Menu menu) {
        Menu existingMenu = menuService.getById(id);
        if (existingMenu == null) {
            return Result.error(404, "菜单不存在");
        }
        menu.setId(id);
        menu.setUpdateTime(LocalDateTime.now());
        menuService.updateById(menu);
        return Result.success("菜单更新成功", menu);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除菜单")
    public Result<String> delete(@PathVariable Long id) {
        Menu menu = menuService.getById(id);
        if (menu == null) {
            return Result.error(404, "菜单不存在");
        }
        menuService.removeById(id);
        return Result.success("菜单删除成功");
    }
}