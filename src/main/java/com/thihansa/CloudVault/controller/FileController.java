package com.thihansa.CloudVault.controller;


import com.thihansa.CloudVault.dto.response.FileDetailsResponse;
import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import com.thihansa.CloudVault.service.FileService;
import com.thihansa.CloudVault.service.impl.S3ConnectionTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(@RequestParam("file")MultipartFile file){

        return ResponseEntity.ok(fileService.uploadFile(file));
    }

    @GetMapping
    public ResponseEntity<List<FileDetailsResponse>> getAllFiles(){
        return ResponseEntity.ok(fileService.getAllFiles());
    }

}
