package com.enterprise.logistics.controller;

import com.enterprise.logistics.entity.Role;
import com.enterprise.logistics.entity.User;
import com.enterprise.logistics.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class UserController {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @RequestMapping(value = "/init-users", method = RequestMethod.GET)
    @ResponseBody
    public String initUsers() {
        // Crea utente admin se non esiste
        User existingAdmin = userRepository.findByUsername("admin");
        if (existingAdmin == null) {
            User admin = new User("admin", 
                                passwordEncoder.encode("password"), 
                                "admin@logistics.com", 
                                Role.ADMIN);
            userRepository.save(admin);
        }
        
        // Crea utente normale se non esiste
        User existingUser = userRepository.findByUsername("user");
        if (existingUser == null) {
            User user = new User("user", 
                               passwordEncoder.encode("user123"), 
                               "user@logistics.com", 
                               Role.USER);
            userRepository.save(user);
        }
        
        return "Users initialized successfully!";
    }
    
    @RequestMapping(value = "/users", method = RequestMethod.GET)
    @ResponseBody
    public String listUsers() {
        List<User> users = userRepository.findAll();
        StringBuilder sb = new StringBuilder();
        sb.append("Users in database:<br>");
        for (User user : users) {
            sb.append("- ").append(user.getUsername())
              .append(" (").append(user.getRole()).append(")<br>");
        }
        return sb.toString();
    }
}