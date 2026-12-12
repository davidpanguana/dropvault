package com.dropvault;

import org.springframework.stereotype.Service;

@Service
public class AttachmentService {

    private final ObjectStorageClient storageClient;

    public AttachmentService(ObjectStorageClient storageClient) {
        this.storageClient = storageClient;
    }

    public String store(String key, byte[] content) {
        if(key == null || key.isBlank()){
            throw new IllegalArgumentException("Key cannot be null or blank");
        }
        if(content == null || content.length == 0){
            throw new IllegalArgumentException("Content cannot be null or empty");
        }
        storageClient.putObject(key, content);
        return key;
    }

}
