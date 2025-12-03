package com.luis.print3d.controller;

import com.luis.print3d.dto.GoogleUserRequest;
import com.luis.print3d.entity.User;
import com.luis.print3d.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @PostMapping("/demo")
    public User createDemoUser() {
        User user = User.builder()
                .googleId("demo-google-id")
                .email("demo@print3d.com")
                .name("Usuario Demo")
                .build();

        return userRepository.save(user);
    }

    @GetMapping
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // 🔹 Endpoint que usa el front cuando logueas con Google
    @PostMapping("/google")
    public User createOrGetGoogleUser(@RequestBody GoogleUserRequest request) {
        return userRepository.findByGoogleId(request.getGoogleId())
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .googleId(request.getGoogleId())
                                .email(request.getEmail())
                                .name(request.getName())
                                .pictureUrl(request.getPictureUrl())
                                .build()
                ));
    }
}
