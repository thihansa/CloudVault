package com.thihansa.CloudVault.service;


import com.thihansa.CloudVault.dto.response.FileDetailsResponse;
import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public interface FileService {


    FileUploadResponse uploadFile(MultipartFile file);

    List<FileDetailsResponse> getAllFiles();

}
