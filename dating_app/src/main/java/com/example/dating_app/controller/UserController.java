package com.example.dating_app.controller;

import com.example.dating_app.entity.UserDetails;
import com.example.dating_app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:9000")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserDetails> createUser(@RequestBody UserDetails request) {UserDetails savedUser = userService.createUser(request);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDetails> getUserById(@PathVariable Long id) {
        UserDetails savedUser = userService.getUserById(id);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/summary")
    public void embedding(@PathVariable String request) {
        userService.embedding(request);
    }

    @PostMapping("/uploadPhoto/{userId}")
    public ResponseEntity<?> addProfilePhoto(@PathVariable Long userId,
                                             @RequestParam("file") MultipartFile file){
        try {
            userService.addProfilePhoto(userId, file);
            return ResponseEntity.ok("File uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error uploading file: " + e.getMessage());
        }
    }


    @GetMapping("/photo/{userId}")
    public ResponseEntity<byte[]> getProfilePhoto(@PathVariable Long userId){
        try {
            byte[] imageData = userService.getProfilePhoto(userId);
            return ResponseEntity.ok().body(imageData);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}
