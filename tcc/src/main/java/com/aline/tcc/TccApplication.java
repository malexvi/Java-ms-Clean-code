package com.aline.tcc;

import com.aline.tcc.domain.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TccApplication {

    public static void main(String[] args) {

        var user = User.builder().id(1L).build();

        SpringApplication.run(TccApplication.class, args);
    }

}
