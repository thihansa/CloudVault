package com.thihansa.CloudVault.service.impl;


import com.thihansa.CloudVault.config.S3Config;
import com.thihansa.CloudVault.dto.response.FileDetailsResponse;
import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import com.thihansa.CloudVault.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final S3Client s3Client;
    private final S3Config s3Config;
    private final S3Service s3Service;

    @Override
    public FileUploadResponse uploadFile(MultipartFile file)  {

        try {
            String objectKey = s3Service.uploadFile(file);

            return FileUploadResponse.builder()
                    .filename(file.getOriginalFilename())
                    .objectKey(objectKey)
                    .bucketName(s3Config.getBucketName())
                    .message("File uploaded successfully")
                    .build();

        }catch (IOException e){
            throw  new RuntimeException("Failed to upload file", e);
        }

    }

    @Override
    public List<FileDetailsResponse> getAllFiles() {

        return s3Service.listFiles()
                .stream()
                .map(s3Object -> FileDetailsResponse.builder()
                        .filename(s3Object.key().substring(
                                s3Object.key().lastIndexOf("_") + 1))
                        .objectKey(s3Object.key())
                        .fileSize(s3Object.size())
                        .lastModified(s3Object.lastModified())
                        .build())
                .toList();
    }

    @Override
    public ResponseInputStream<GetObjectResponse> downloadFile(String objectKey) {
        return s3Service.downloadFile(objectKey);
    }

    @Override
    public void deleteFile(String objectKey) {
        s3Service.deleteFile(objectKey);
    }
}
