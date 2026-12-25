package com.srinu.springbootjdbc;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
@Component
public class DatabaseOperations {
	@Autowired
	JdbcTemplate jdbcTemplate;
	public void addProduct() {
	    String query = "INSERT INTO PRODUCT VALUES(106,'VIVO',12000)";
	    int result = jdbcTemplate.update(query);
	    System.out.println(result + " Product inserted successfully");
	}
	public void deleteProduct() {
	    String query = "DELETE FROM PRODUCT WHERE ID=104";
	    int result = jdbcTemplate.update(query);
	    System.out.println(result + " Product deleted successfully");
	}
}
