package com.thihansa.CloudVault.controller;


import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import com.thihansa.CloudVault.service.FileService;
import com.thihansa.CloudVault.service.impl.S3ConnectionTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(@RequestParam("file")MultipartFile file){

        return ResponseEntity.ok(fileService.uploadFile(file));
    }

}
