package com.wang.product;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.wang.product.dao")
public class WangMallApplication {
    public static void main(String[] args) {
        SpringApplication.run(WangMallApplication.class, args);
    }
}
