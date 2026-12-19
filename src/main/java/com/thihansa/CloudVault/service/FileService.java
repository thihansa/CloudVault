package com.thihansa.CloudVault.service;


import com.thihansa.CloudVault.dto.response.FileDetailsResponse;
import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

import java.util.List;


public interface FileService {


    FileUploadResponse uploadFile(MultipartFile file);

    List<FileDetailsResponse> getAllFiles();

    ResponseInputStream<GetObjectResponse> downloadFile(String objectKey);

    void deleteFile(String objectKey);
}
