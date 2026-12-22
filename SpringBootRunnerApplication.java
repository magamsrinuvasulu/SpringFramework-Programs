package com.srinu.SpringRunners;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
@SpringBootApplication
public class SpringBootRunnerApplication {
	public static void main(String[] args) {
		System.out.println("Before run Method....");
		ConfigurableApplicationContext container=SpringApplication.run(SpringBootRunnerApplication.class,args);
		System.out.println("After rum Method....");
		Product product=(Product)container.getBean("product");
		System.out.println(product.getCategory());
		System.out.println(product.getPrice());
		System.out.println(product.getProductId());
		System.out.println(product.getProductName());
		System.out.println(product.getQuantity());
		System.out.println(product.getClass());
		System.out.println(product.getCreatedTime());
	}
}
