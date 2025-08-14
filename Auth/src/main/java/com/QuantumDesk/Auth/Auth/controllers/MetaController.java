package com.QuantumDesk.Auth.Auth.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;

@RestController
@RequestMapping("/")
public class MetaController  {

    @GetMapping("/")
    public ResponseEntity<String> Get(){
        return ResponseEntity.ok("Auth Server running");
    }
}
