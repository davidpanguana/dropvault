package com.dropvault;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
}
