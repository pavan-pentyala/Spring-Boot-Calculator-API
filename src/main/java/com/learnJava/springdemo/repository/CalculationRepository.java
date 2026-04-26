package com.learnJava.springdemo.repository;

import com.learnJava.springdemo.model.CalculationRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CalculationRepository {


    private final String insertQuery = "INSERT INTO CALCULATION_RECORD(OPERATION, OPERAND_A, OPERAND_B, RESULT)" +
                                       " VALUES(?,?,?,?)";
    private final String searchQuery = "SELECT * FROM CALCULATION_RECORD";


    private JdbcTemplate jdbcTemplate;
    @Autowired
    public CalculationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    private final RowMapper<CalculationRecord> rowMapper =
            (rs, rowNum) -> new CalculationRecord(
                    rs.getInt("CALC_ID"),
                    rs.getString("OPERATION"),
                    rs.getDouble("OPERAND_A"),
                    rs.getDouble("OPERAND_B"),
                    rs.getDouble("RESULT")
            );

    public void save(String operation, double a, double b, double result){

        jdbcTemplate.update(insertQuery,operation.toUpperCase(),a,b,result);
    }

    public List<CalculationRecord> findAll(){
        return jdbcTemplate.query(searchQuery,rowMapper);
    }



}
