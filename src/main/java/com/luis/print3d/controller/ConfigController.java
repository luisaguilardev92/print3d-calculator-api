package com.luis.print3d.controller;

import com.luis.print3d.dto.UserConfigRequest;
import com.luis.print3d.entity.User;
import com.luis.print3d.entity.UserConfig;
import com.luis.print3d.repository.UserConfigRepository;
import com.luis.print3d.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/config/users/{userId}")
@RequiredArgsConstructor
public class ConfigController {

    private final UserRepository userRepository;
    private final UserConfigRepository configRepository;

    @PostMapping
    public UserConfig saveConfig(
            @PathVariable Long userId,
            @RequestBody UserConfigRequest request
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User no encontrado"));

        // si ya tiene config, la actualizamos
        UserConfig config = user.getConfig();
        if (config == null) {
            config = new UserConfig();
            config.setUser(user);
        }

        config.setPrecioPorKilo(request.getPrecioPorKilo());
        config.setPrecioPorHora(request.getPrecioPorHora());
        config.setMargenGananciaPorcentaje(request.getMargenGananciaPorcentaje());

        user.setConfig(config);

        return configRepository.save(config);
    }

    @GetMapping
    public UserConfig getConfig(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User no encontrado"));

        if (user.getConfig() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Configuración no encontrada");

        }

        return user.getConfig();
    }

    @PutMapping
    public UserConfig updateConfig(@PathVariable String userId, @RequestBody UserConfigRequest entity) {
                System.out.println(userId);
                System.out.println(entity);

       User user = userRepository.findByGoogleId(userId).orElseThrow(() -> new RuntimeException("User no encontrado"));
    UserConfig config = user.getConfig();
    if (config == null) {
        config = new UserConfig();
        config.setUser(user);
    }

    config.setPrecioPorKilo(entity.getPrecioPorKilo());
    config.setPrecioPorHora(entity.getPrecioPorHora());
    config.setMargenGananciaPorcentaje(entity.getMargenGananciaPorcentaje());

    return configRepository.save(config);

    }
}
