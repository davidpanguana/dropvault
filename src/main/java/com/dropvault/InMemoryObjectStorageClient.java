package com.dropvault;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryObjectStorageClient implements ObjectStorageClient {

    private final Map<String, byte[]> storage = new ConcurrentHashMap<>();

    @Override
    public void putObject(String key, byte[] content) {
        storage.put(key, content);
    }


}
