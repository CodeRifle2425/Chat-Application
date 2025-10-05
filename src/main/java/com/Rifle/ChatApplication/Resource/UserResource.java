package com.Rifle.ChatApplication.Resource;

import com.Rifle.ChatApplication.Domain.User;
import com.Rifle.ChatApplication.Repository.UserRepo;
import com.Rifle.ChatApplication.Service.ServiceImpl.Cache;
import com.Rifle.ChatApplication.Service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/user")
public class UserResource {

    private final Logger log = LoggerFactory.getLogger(UserResource.class);
    private final UserService userService;

    @Autowired
    private UserRepo userRepo;

    public UserResource(UserService userService) {
        this.userService = userService;
    }

    @GetMapping()
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello User");
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {

        Cache cache = Cache.getInstance();

        // check if the user is in the cache
        if (cache.contains(id)){
            log.debug("Searched in Cache {}", id);
            return ResponseEntity.ok(cache.getId(id));
        }

        // not in cache -> find in db
        Optional<User> user = userRepo.findById(id);

        // if found in db -> store in the cache
        if (user.isPresent()){
            cache.put(id, user.get());
        }

        return user.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

}
