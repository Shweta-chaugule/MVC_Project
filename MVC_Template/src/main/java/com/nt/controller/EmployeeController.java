package com.nt.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.nt.entities.Employee;
import com.nt.service.EmpService;

@Controller
public class EmployeeController {

	@Autowired
	EmpService es;

	@RequestMapping("/editUser")
	public String editUser(@RequestParam("id") int id, Model m) {
		// Get the employee for editing
		Employee e = es.getUser(id);
		m.addAttribute("employee", e); // For the edit form

		// Get the full list for display in the table
		List<Employee> list = es.getAllUser();
		m.addAttribute("emplist", list); // ✅ Now JSP can loop properly

		// Show JSP
		return "viewAll";
	}

	/* Add User */
	@RequestMapping(value = "/addUser", method = RequestMethod.POST)
	public String addUser(@ModelAttribute Employee e) {
		es.addUser(e);
		return "redirect:viewAll";
	}

	/* Update User */
	@RequestMapping(value = "/updateUser", method = RequestMethod.POST)
	public String updateUser(@ModelAttribute Employee e) {
		es.updateUser(e);
		return "redirect:viewAll";
	}

	/* Delete User */
	@RequestMapping(value = "/deleteUser", method = RequestMethod.POST)
	public String removeUser(@RequestParam("id") int id) {
		es.deleteUser(id);
		return "redirect:viewAll";
	}
	
	@RequestMapping("/searchUser")
	public String getUser(@RequestParam("name") String name, Model m) {
	    Employee e = es.searchUser(name);

	    if (e != null) {
	        // show only the searched employee
	        m.addAttribute("emplist", java.util.Arrays.asList(e));
	    } else {
	        // no employee found
	        m.addAttribute("error", "No employee found with name like: " + name);
	        m.addAttribute("emplist", java.util.Collections.emptyList());
	    }

	    return "index";  // ✅ reload index.jsp with search results
	}

	
	
	/*
	 * Get Single User
	 */
	  @RequestMapping("/getUser") public String getUser(@RequestParam("id") int id,
	  Model m) { Employee e = es.getUser(id); m.addAttribute("employee", e);
	  return  "select";
	  
	  }
	  
	 

	/* Get All Users */
	@RequestMapping("/viewAll")
	public String getAllUser(HttpSession hs, Model m) {

		String loggedInUser = (String) hs.getAttribute("user");
		List<Employee> list = es.getAllUser();

		m.addAttribute("loggedInUser", loggedInUser);
		m.addAttribute("emplist", list);

		return "index"; // shows all employees
	}
}
