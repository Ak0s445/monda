package com.example.models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EmployeeSource implements EmployAccessible {
    Database database;

    public EmployeeSource(Database database) {
        this.database = database;
    }

    @Override

    public ArrayList<Employee> index() {
        try {
            return tryIndex();
        } catch (Exception e) {
           System.err.println(e.getMessage());
           return null;
        }
    }
    public ArrayList<Employee> tryIndex() throws SQLException {
        Connection conn = database.connect();
        Statement stmt = conn.createStatement();
        String sql = "select * from employees";
        ResultSet rs = stmt.executeQuery(sql);
        ArrayList<Employee> empList = new ArrayList<>();

        while(rs.next()) {
            Employee emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setCity(rs.getString("city"));
            emp.setSalary(rs.getBigDecimal("salary"));
            empList.add(emp);
        }


        return empList;
    }

    @Override
    public void store(Employee emp) {
       

    }

    @Override
    public void update(Employee emp, int id) {
        

    }

    @Override
    public void destroy(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'destroy'");
    }
    
}
