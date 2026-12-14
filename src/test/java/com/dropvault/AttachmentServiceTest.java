package com.dropvault;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class AttachmentServiceTest {

    @Mock
    private ObjectStorageClient storageClient;

    @InjectMocks
    private AttachmentService attachmentService;

    @Test
    void shouldStoreValidAttachment(){
        byte [] data = "hello".getBytes();

        String savedKey = attachmentService.store("receipt/inv-1.txt", data);
        assertEquals("receipt/inv-1.txt", savedKey);
        verify(storageClient).putObject("receipt/inv-1.txt", data);
    }

    @Test
    void shouldRejectBlankKeyWithoutCallingStorage(){
        byte [] data = "hello".getBytes();

        assertThrows(IllegalArgumentException.class,
                () -> attachmentService.store(" ", data));

        verifyNoInteractions(storageClient);
    }

    @Test
    void shouldRejectNullKeyWithoutCallingStorage(){
        byte[] data = "hello".getBytes();

        assertThrows(IllegalArgumentException.class,
                () -> attachmentService.store(null, data));

        verifyNoInteractions(storageClient);
    }

    @Test
    void shouldRejectNullContentWithoutCallingStorage() {
        assertThrows(IllegalArgumentException.class,
                () -> attachmentService.store("receipt/inv-1.txt", null));

        verifyNoInteractions(storageClient);
    }

    @Test
    void shouldRejectEmptyContentWithoutCallingStorage() {
        byte[] emptyContent = new byte[0];

        assertThrows(IllegalArgumentException.class,
                () -> attachmentService.store("receipt/inv-1.txt", emptyContent));

        verifyNoInteractions(storageClient);
    }

    @Test
    void shouldRejectEmptyKeyWithoutCallingStorage() {
        byte[] data = "hello".getBytes();

        assertThrows(IllegalArgumentException.class,
                () -> attachmentService.store("", data));

        verifyNoInteractions(storageClient);
    }

    @Test
    void shouldPropagateStorageFailure(){
        String key = "receipt/inv-1.txt";
        byte[] data = "hello".getBytes();

        doThrow(new RuntimeException("Storage unavailable"))
                .when(storageClient).putObject(key, data);

        assertThrows(RuntimeException.class,
                () -> attachmentService.store(key, data));

        verify(storageClient).putObject(key, data);
    }
}
