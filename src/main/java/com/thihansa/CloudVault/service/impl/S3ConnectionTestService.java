package com.thihansa.CloudVault.service.impl;

import com.thihansa.CloudVault.config.S3Config;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.HeadBucketRequest;

@Service
@RequiredArgsConstructor
public class S3ConnectionTestService {


    private final S3Client s3Client;
    private final S3Config s3Config;

    public boolean testConnection(){

        s3Client.headBucket(
                HeadBucketRequest.builder()
                        .bucket(s3Config.getBucketName())
                        .build()
        );

        return true;
    }
}
