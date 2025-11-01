package com.Rifle.ChatApplication.Resource;

import com.Rifle.ChatApplication.Domain.Enumerator.Role;
import com.Rifle.ChatApplication.Domain.User;
import com.Rifle.ChatApplication.Repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/")
public class ClientResource {

    private final Logger log = LoggerFactory.getLogger(com.Rifle.ChatApplication.Resource.ClientResource.class);

    @Autowired
    private UserRepo userRepo;

    @GetMapping()
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello Admin");
    }

    @GetMapping("getUser/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id, @AuthenticationPrincipal User loggedInUser){

        if (loggedInUser != null && loggedInUser.getRole() == Role.ADMIN){

            Optional<User> userDetail = userRepo.findById(id);

            if (userDetail.isPresent() && !userDetail.isEmpty()){
                return ResponseEntity.ok(userDetail.get());
            }
            else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("User Not Found With ID: "+id);
            }
        }
        else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Access denied: Only admin users can access this resource."));
        }
    }
}
