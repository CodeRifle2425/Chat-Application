package com.Rifle.ChatApplication.Resource;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminResource {

    @GetMapping()
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello Admin");
    }

}
