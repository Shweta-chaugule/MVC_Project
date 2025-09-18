package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.nt.Dao.UserDao;

@Controller
public class LoginController {

    @Autowired
     UserDao userDao;

    // ✅ Show login page when user goes to /login
    @GetMapping("/login")
    public String showLoginForm() {
        return "loginForm";  // matches your loginForm.jsp
    }

    // ✅ Process login form
    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        Model model) {

        boolean isValid = userDao.validateUser(username, password);

        if (isValid) {
            // ✅ If login success → redirect to home (index.jsp or dashboard)
            return "redirect:/viewAll";
        } else {
            // ✅ Show error on the same login page
            model.addAttribute("error", "Invalid Username or Password!");
            return "loginForm";
        }
    }

    // ✅ After login success → show index page
   
}
