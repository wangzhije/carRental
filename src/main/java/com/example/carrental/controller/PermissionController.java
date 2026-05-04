package com.example.carrental.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.carrental.common.Result;
import com.example.carrental.entity.Permission;
import com.example.carrental.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/permissions")
@Tag(name = "权限管理", description = "权限增删改查接口")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping
    @Operation(summary = "分页查询权限列表")
    public Result<IPage<Permission>> list(@RequestParam(defaultValue = "1") Integer pageNum,
                                          @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Permission> page = new Page<>(pageNum, pageSize);
        IPage<Permission> permissionPage = permissionService.page(page);
        return Result.success(permissionPage);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询权限")
    public Result<Permission> getById(@PathVariable Long id) {
        Permission permission = permissionService.getById(id);
        if (permission == null) {
            return Result.error(404, "权限不存在");
        }
        return Result.success(permission);
    }

    @PostMapping
    @Operation(summary = "创建权限")
    public Result<Permission> create(@RequestBody Permission permission) {
        permission.setCreateTime(LocalDateTime.now());
        permission.setUpdateTime(LocalDateTime.now());
        permissionService.save(permission);
        return Result.success("权限创建成功", permission);
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新权限")
    public Result<Permission> update(@PathVariable Long id, @RequestBody Permission permission) {
        Permission existingPermission = permissionService.getById(id);
        if (existingPermission == null) {
            return Result.error(404, "权限不存在");
        }
        permission.setId(id);
        permission.setUpdateTime(LocalDateTime.now());
        permissionService.updateById(permission);
        return Result.success("权限更新成功", permission);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除权限")
    public Result<String> delete(@PathVariable Long id) {
        Permission permission = permissionService.getById(id);
        if (permission == null) {
            return Result.error(404, "权限不存在");
        }
        permissionService.removeById(id);
        return Result.success("权限删除成功");
    }
}