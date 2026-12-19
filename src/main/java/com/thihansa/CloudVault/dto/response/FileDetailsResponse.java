package com.thihansa.CloudVault.dto.response;


import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class FileDetailsResponse {

    private String filename;
    private String objectKey;
    private Long fileSize;
    private Instant lastModified;

}
