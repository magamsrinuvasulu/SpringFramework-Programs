package com.srinu.springbootjdbc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
@SpringBootApplication
public class SpringBootJdbcApplication {
	public static void main(String[] args) {
	    ConfigurableApplicationContext container =
	        SpringApplication.run(SpringBootJdbcApplication.class, args);
	    DatabaseOperations dbOperations =
	        container.getBean("databaseOperations", DatabaseOperations.class);
	    dbOperations.addProduct();
	    dbOperations.deleteProduct();
	}
}
