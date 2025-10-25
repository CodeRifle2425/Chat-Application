package com.Rifle.ChatApplication.Resource;

import com.Rifle.ChatApplication.Domain.User;
import com.Rifle.ChatApplication.Repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminResource {

    private final Logger log = LoggerFactory.getLogger(AdminResource.class);

    @Autowired
    private UserRepo userRepo;

    @GetMapping()
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello Admin");
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){

        Optional<User> user = userRepo.findById(id);

        if (user.isPresent() && !user.isEmpty()){
            return ResponseEntity.ok(user.get());
        }
        else {
            return ResponseEntity.notFound().build();
        }

    }

}
