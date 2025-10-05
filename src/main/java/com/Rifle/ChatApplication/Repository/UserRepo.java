package com.Rifle.ChatApplication.Repository;

import com.Rifle.ChatApplication.Domain.Enumerator.Role;
import com.Rifle.ChatApplication.Domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    User findByRole(Role role);

//    Optional<User> findById(Long id);

}
