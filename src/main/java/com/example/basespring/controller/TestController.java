package com.example.basespring.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class TestController {

    @GetMapping("/test")
    public String testLog() {
        log.trace("这是一条TRACE日志");
        log.debug("这是一条DEBUG日志");
        log.info("这是一条INFO日志");
        log.warn("这是一条WARN日志");
        log.error("这是一条ERROR日志");

        return "日志测试成功，请查看控制台和日志文件";
    }
}
