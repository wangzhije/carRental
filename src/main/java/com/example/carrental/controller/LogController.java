package com.example.carrental.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.carrental.common.Result;
import com.example.carrental.entity.Log;
import com.example.carrental.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
@Tag(name = "日志管理", description = "日志查询接口")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping
    @Operation(summary = "分页查询日志列表")
    public Result<IPage<Log>> list(@RequestParam(defaultValue = "1") Integer pageNum,
                                   @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Log> page = new Page<>(pageNum, pageSize);
        IPage<Log> logPage = logService.page(page);
        return Result.success(logPage);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询日志")
    public Result<Log> getById(@PathVariable Long id) {
        Log log = logService.getById(id);
        if (log == null) {
            return Result.error(404, "日志不存在");
        }
        return Result.success(log);
    }
}