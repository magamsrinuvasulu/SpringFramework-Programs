package com.srinu.SpringbootJdbcApi;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
@Component
public class DatabaseOperationsO {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public void addPatient() {
        String query = "INSERT INTO PATIENT VALUES (4,'RajaShekhar',36,'Stomach Pain','9502432139')";
        int add = jdbcTemplate.update(query);
        System.out.println("Patient Registered: " + add);
    }
    public void updatePatient() {
        String query = "UPDATE PATIENT SET DISEASE='Malaria' WHERE PAIENT_ID=1";
        int update = jdbcTemplate.update(query);
        System.out.println("Patient Updated: " + update);
    }
    public void deletePatient() {
        String query = "DELETE FROM PATIENT WHERE DISEASE='Cold'";
        int delete = jdbcTemplate.update(query);
        System.out.println("Patient Deleted: " + delete);
    }
    public void searchPatient() {
        String query = "SELECT COUNT(*) FROM PATIENT WHERE PAIENT_ID=1";
        Integer search = jdbcTemplate.queryForObject(query, Integer.class);
        System.out.println("Patient Found: " + (search > 0));
    }
}