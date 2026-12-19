package com.thihansa.CloudVault.service.impl;


import com.thihansa.CloudVault.config.S3Config;
import com.thihansa.CloudVault.dto.response.FileUploadResponse;
import com.thihansa.CloudVault.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.core.sync.ResponseTransformer;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class S3Service {

    private final S3Client s3Client;
    private final S3Config s3Config;

    public String uploadFile(MultipartFile file) throws IOException {

        String filename = file.getOriginalFilename();
        String objectKey = UUID.randomUUID() + "-" + filename;

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(s3Config.getBucketName())
                .key(objectKey)
                .contentType(file.getContentType())
                .build();

        s3Client.putObject(
                putObjectRequest,
                RequestBody.fromInputStream(file.getInputStream(), file.getSize())
        );

        return objectKey;
    }

    public List<S3Object> listFiles(){

        ListObjectsV2Request listObjectsV2Request = ListObjectsV2Request.builder()
                .bucket(s3Config.getBucketName())
                .build();

        ListObjectsV2Response response = s3Client.listObjectsV2(listObjectsV2Request);

        return response.contents();
    }

    public ResponseInputStream<GetObjectResponse> downloadFile(String objectKey){

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(s3Config.getBucketName())
                .key(objectKey)
                .build();

        return s3Client.getObject(request);
    }

    public void deleteFile(String objectKey){

        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                .bucket(s3Config.getBucketName())
                .key(objectKey)
                .build();

        s3Client.deleteObject(deleteObjectRequest);
    }
}
