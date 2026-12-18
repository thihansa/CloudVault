package com.thihansa.CloudVault.service;


import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;


public interface FileService {


    FileUploadResponse uploadFile(MultipartFile file);

}
