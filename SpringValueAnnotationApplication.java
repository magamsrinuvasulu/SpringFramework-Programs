package com.srinuvasulu.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
@SpringBootApplication
public class SpringValueAnnotationApplication {
	public static void main(String[] args) {
		ConfigurableApplicationContext container =SpringApplication.run(SpringValueAnnotationApplication.class, args);
		DatabaseConfiguration dbConfig=(DatabaseConfiguration)container.getBean("databaseConfiguration");
		System.out.println(dbConfig.getPort());
		System.out.println(dbConfig.getUrl());
		System.out.println(dbConfig.getUserName());
		System.out.println(dbConfig.getPassword());
		System.out.println(dbConfig.getDbProfile());
	}
}
