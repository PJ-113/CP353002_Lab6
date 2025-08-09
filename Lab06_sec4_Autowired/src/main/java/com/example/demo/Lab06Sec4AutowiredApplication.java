package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages="com.example")
//@ComponentScan(basePackages={"com.example.services","com.example.controller","com.example.model"})
public class Lab06Sec4AutowiredApplication {

	public static void main(String[] args) {
		SpringApplication.run(Lab06Sec4AutowiredApplication.class, args);
	}

}
