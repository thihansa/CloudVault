package com.thihansa.CloudVault.dto.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FileUploadResponse {

    private String filename;
    private String objectKey;
    private String bucketName;
    private String message;


}
