package org.example.controllers;

import org.example.entity.User;
import org.example.dto.UserDto;
import org.example.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class UserController {

    private final UserService service;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserController(UserService service, PasswordEncoder passwordEncoder) {
        this.service = service;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/users/{id}")
    public Optional<User> search(@RequestParam UUID id){
        return service.search(id);
    }

    @PostMapping("/users")
    public User create(@RequestBody UserDto.UserCreateRequest userCreateRequest){
        return service.create(userCreateRequest);
    }

    @DeleteMapping("/users/{id}")
    public Optional<User> delete(@RequestParam UUID id){
        return service.delete(id);
    }

    @GetMapping("/users")
    public List<User> getAll(){
        return service.getAll();
    }

    @PostMapping("/users/login")
    public ResponseEntity<UserDto.LoginSuccessful> login(@RequestBody UserDto.Login login){
        Optional<User> userOpt = service.searchByName(login.getName());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        User user = userOpt.get();
        if (!passwordEncoder.matches(login.getPassword(), user.getPassword())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
            return ResponseEntity.ok(UserDto.LoginSuccessful.from(user));
    }

    @PostMapping("/users/registration")
    public ResponseEntity<UserDto.RegistrationSuccessful> reg(@RequestBody UserDto.Registration registration){
        Optional<User> userOpt = service.searchByName(registration.getName());
        if (userOpt.get().equals(null)){
            User user = service.reg(registration.getName(), passwordEncoder.encode(registration.getPassword()));
            return ResponseEntity.ok(UserDto.RegistrationSuccessful.from(user));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
