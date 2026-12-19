package com.thihansa.CloudVault.controller;


import com.thihansa.CloudVault.dto.response.FileDetailsResponse;
import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import com.thihansa.CloudVault.service.FileService;
import com.thihansa.CloudVault.service.impl.S3ConnectionTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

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

    @GetMapping("/download/{objectKey}")
    public ResponseEntity<InputStreamResource> downloadFile(@PathVariable String objectKey){

        ResponseInputStream<GetObjectResponse> s3Object = fileService.downloadFile(objectKey);

        String fileName = objectKey.substring(objectKey.lastIndexOf("_") + 1);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(s3Object));
    }

    @DeleteMapping("/{objectKey}")
    public ResponseEntity<String> deleteFile(@PathVariable String objectKey){
        fileService.deleteFile(objectKey);
        return ResponseEntity.ok("File deleted successfully");
    }

}
