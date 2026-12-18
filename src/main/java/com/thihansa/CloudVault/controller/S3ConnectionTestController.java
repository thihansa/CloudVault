package com.thihansa.CloudVault.controller;


import com.thihansa.CloudVault.service.S3ConnectionTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/test")
@RequiredArgsConstructor
public class S3ConnectionTestController {

    private final S3ConnectionTestService s3ConnectionTestService;

    @GetMapping("/s3")
    public String tests3Connection(){

        s3ConnectionTestService.testConnection();
        return "CloudVault successfully connected to Amazon s3";
    }



}
