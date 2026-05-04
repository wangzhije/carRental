package com.example.carrental.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.carrental.common.Result;
import com.example.carrental.entity.Role;
import com.example.carrental.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/roles")
@Tag(name = "角色管理", description = "角色增删改查接口")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    @Operation(summary = "分页查询角色列表")
    public Result<IPage<Role>> list(@RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Role> page = new Page<>(pageNum, pageSize);
        IPage<Role> rolePage = roleService.page(page);
        return Result.success(rolePage);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询角色")
    public Result<Role> getById(@PathVariable Long id) {
        Role role = roleService.getById(id);
        if (role == null) {
            return Result.error(404, "角色不存在");
        }
        return Result.success(role);
    }

    @PostMapping
    @Operation(summary = "创建角色")
    public Result<Role> create(@RequestBody Role role) {
        role.setCreateTime(LocalDateTime.now());
        role.setUpdateTime(LocalDateTime.now());
        roleService.save(role);
        return Result.success("角色创建成功", role);
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新角色")
    public Result<Role> update(@PathVariable Long id, @RequestBody Role role) {
        Role existingRole = roleService.getById(id);
        if (existingRole == null) {
            return Result.error(404, "角色不存在");
        }
        role.setId(id);
        role.setUpdateTime(LocalDateTime.now());
        roleService.updateById(role);
        return Result.success("角色更新成功", role);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除角色")
    public Result<String> delete(@PathVariable Long id) {
        Role role = roleService.getById(id);
        if (role == null) {
            return Result.error(404, "角色不存在");
        }
        roleService.removeById(id);
        return Result.success("角色删除成功");
    }
}