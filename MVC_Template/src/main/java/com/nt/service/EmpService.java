package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Dao.EmpDao;
import com.nt.entities.Employee;

@Service
public class EmpService {
    
    @Autowired
    EmpDao ed;

    /* Add User */
    public boolean addUser(Employee e) {
        return ed.addUser(e);
    }

    /* Update User */
    public boolean updateUser(Employee e) {
        return ed.updateUser(e);
    }

    /* Delete User */
    public boolean deleteUser(int id) {
        return ed.deleteUser(id);
    }

	/* for search bar */
    public Employee searchUser(String name) {
        return ed.searchUser(name);
    }
    
    /* Get Single User */
    
    public Employee getUser(int id) {
        return ed.getUser(id);
    }
    

    
    /* Get All Users */
    public List<Employee> getAllUser() {
        return ed.getAllUser();
    }

	
}
