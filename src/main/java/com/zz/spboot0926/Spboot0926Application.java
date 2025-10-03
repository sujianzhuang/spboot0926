package com.zz.spboot0926;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.oas.annotations.EnableOpenApi;

@SpringBootApplication
@EnableOpenApi
@MapperScan("com.zz.spboot0926.dao")
public class Spboot0926Application {

    public static void main(String[] args) {
        SpringApplication.run(Spboot0926Application.class, args);
    }

}
