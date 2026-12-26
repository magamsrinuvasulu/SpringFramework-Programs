package com.srinu.SpringbootJdbcApi;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
@SpringBootApplication
public class SpringbootJdbcHospitalApplication {
	public static void main(String[] args) {
		ConfigurableApplicationContext container=SpringApplication.run(SpringbootJdbcHospitalApplication.class, args);
		DatabaseOperations hospital =container.getBean(DatabaseOperations.class);
		hospital.addPatient();
		hospital.updatePatient();
		hospital.deletePatient();
		hospital.searchPatient();
	}
}
