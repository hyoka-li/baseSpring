package com.example.basespring;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.Environment;

@Slf4j
@SpringBootApplication
public class BaseSpringApplication {

    public static void main(String[] args) {
        var app = new SpringApplication(BaseSpringApplication.class);
        // 添加应用启动完成监听器
        app.addListeners((ApplicationListener<ApplicationReadyEvent>) event -> {
            Environment env = event.getApplicationContext().getEnvironment();

            String port = env.getProperty("server.port", "8080");
            String contextPath = env.getProperty("server.servlet.context-path", "");
            String applicationName = env.getProperty("spring.application.name", "application");

            log.info("🚀 =========================================");
            log.info("🚀 {} 启动成功!", applicationName);
            log.info("🚀 端口: {}", port);
            log.info("🚀 上下文路径: {}", contextPath.isEmpty() ? "/" : contextPath);
            log.info("🚀 本地访问: http://localhost:{}{}", port, contextPath);
            log.info("🚀 =========================================");
        });

        app.run(args);
    }

}
