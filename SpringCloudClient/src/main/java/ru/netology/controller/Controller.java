package ru.netology.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class Controller {

    @Value("${config.vers}")
    private String versionConfig;

    @Value("${config.status}")
    private String statusConfig;

    @GetMapping("/getConfig")
    public String getStatusVersConfig() {
        return String.format("%s - version configuration %s", statusConfig, versionConfig);
    }
}