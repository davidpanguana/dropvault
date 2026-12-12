package com.dropvault;

public interface ObjectStorageClient {
    void putObject(String key, byte[] content);
}
