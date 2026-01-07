package com.example.springbootproject;

import com.example.springbootproject.bean.UserConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringBootProjectApplication {

    public static void main(String[] args) {

        SpringApplication.run(SpringBootProjectApplication.class, args);
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");


        UserConfig obj = (UserConfig) context.getBean("userConfigBean");
    }
}
