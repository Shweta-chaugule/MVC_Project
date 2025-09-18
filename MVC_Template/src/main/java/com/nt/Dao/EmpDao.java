package com.nt.Dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.nt.entities.Employee;

@Repository
public class EmpDao {

    @Autowired
    JdbcTemplate jdbcTemplate;

    /* Add User */
    public boolean addUser(Employee e) {
        int rs = 0;
        try {
            Object[] args = { e.getId(), e.getName(), e.getSal() };
            rs = jdbcTemplate.update("INSERT INTO emp_data (id, name, sal) VALUES (?, ?, ?)", args);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return rs >= 1;
    }

    /* Update User */
    public boolean updateUser(Employee e) {
        int rs = 0;
        try {
            Object args[] = { e.getName(), e.getSal(), e.getId() };
            rs = jdbcTemplate.update("UPDATE emp_data SET name = ?, sal = ? WHERE id = ?", args);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return rs >= 1;
    }
    
    
    public boolean deleteUser(int id ) {
      	
      	int rs = 0;
      	try {
              Object[] args = {id};
               rs = jdbcTemplate.update("delete from emp_data where id = ?",args);

    			
    		} catch (Exception e2) {
    			e2.printStackTrace();
    		}
      	
      	if (rs>=1) {
      		return true;
    			
    		}
      	return false;
      }
      
      
      public Employee searchUser(String name) {
    		
    		Employee rs = null;
    	
    		try {
    			
    			Object args[] = {name};
    			
    			    rs  = jdbcTemplate.queryForObject("select * from emp_data WHERE name = ?",args, new RowMapper<Employee>() {

    				@Override
    				public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
    					
    					Employee e = new Employee();
    					e.setId(rs.getInt("id"));
    					e.setName(rs.getString("name"));
    					e.setSal(rs.getInt("sal"));
    					
    					return e;
    				}
    				
    			});
    			
    			} catch (Exception e2) {
    				e2.printStackTrace();
    			}
    		return rs;
    		
    	}	
      
      public Employee getUser(int id) {
  		
  		Employee rs = null;
  	
  		try {
  			
  			Object args[] = {id};
  			
  			    rs  = jdbcTemplate.queryForObject("select * from emp_data WHERE id = ?",args, new RowMapper<Employee>() {

  				@Override
  				public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
  					
  					Employee e = new Employee();
  					e.setId(rs.getInt("id"));
  					e.setName(rs.getString("name"));
  					e.setSal(rs.getInt("sal"));
  					
  					return e;
  				}
  				
  			});
  			
  			} catch (Exception e2) {
  				e2.printStackTrace();
  			}
  		return rs;
  		
      

        } 
      
      public List<Employee> getAllUser() {
    		
    		List<Employee> list = null;
    	
    		try {
    			
    			    list  = jdbcTemplate.query("select * from emp_data", new RowMapper<Employee>() {

    				@Override
    				public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
    					
    					Employee e = new Employee();
    					e.setId(rs.getInt(1));
    					e.setName(rs.getString(2));
    					e.setSal(rs.getInt(3));
    					
    					return e;
    				}
    				
    			});
    			    return list;
    			
    			} catch (Exception e2) {
    				e2.printStackTrace();
    			}
    		return list;
    		
    	}

      public int login(String userName, String password) {
    	  
    	  Integer rs =0;
    	  
    	  try {
    			Object args[] = {userName,password};
    			  rs  = jdbcTemplate.queryForObject("select * from emp_data",args, new RowMapper<Integer>() {

    					@Override
    					public Integer mapRow(ResultSet rs, int rowNum) throws SQLException {
    						
    						int count = rs.getInt(1);
    						return count;
    					}
    					
    				});

    		
    	} catch (Exception e2) {
    		e2.printStackTrace();
    	}
    	return rs;
      }	
    }



    
