package com.eugenio.webServices;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping(value = "/users")
public class UserResource {
    @GetMapping("path")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    public ResponseEntity<User> findAll() {
        User u = new User(1L, "Eugenio", "eugenio@example.com", "123456789", "12345");
        return ResponseEntity.ok(u);
    }
}
