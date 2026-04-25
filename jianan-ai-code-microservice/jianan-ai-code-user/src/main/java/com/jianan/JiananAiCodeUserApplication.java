package com.jianan;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@MapperScan("com.jianan.mapper")
@ComponentScan("com.jianan")
@EnableDubbo
public class JiananAiCodeUserApplication {

    public static void main(String[] args) {
        SpringApplication.run(JiananAiCodeUserApplication.class, args);
    }

}
