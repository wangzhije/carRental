package com.example.carrental.controller;

import com.example.carrental.common.Result;
import com.example.carrental.entity.User;
import com.example.carrental.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证管理", description = "登录认证接口")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        if (username == null || password == null) {
            return Result.error(400, "用户名或密码不能为空");
        }

        User user = userService.lambdaQuery()
                .eq(User::getUsername, username)
                .one();

        if (user == null) {
            return Result.error(401, "用户不存在");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return Result.error(401, "密码错误");
        }

        if (user.getStatus() == 0) {
            return Result.error(403, "账号已被禁用");
        }

        user.setLastLoginTime(LocalDateTime.now());
        userService.updateById(user);

        Map<String, Object> tokenData = new HashMap<>();
        tokenData.put("token", "mock-token-" + user.getId());
        tokenData.put("userInfo", user);

        return Result.success("登录成功", tokenData);
    }

    @GetMapping("/userInfo")
    @Operation(summary = "获取当前用户信息")
    public Result<User> getUserInfo() {
        return Result.success(new User());
    }
}