package com.omni.scaffolding.modules.system.service;

import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.file.StoredObject;
import com.omni.scaffolding.config.OmniFileProperties;
import com.omni.scaffolding.infra.file.FileContentSigner;
import com.omni.scaffolding.infra.file.FileStorageEngine;
import com.omni.scaffolding.modules.system.mapper.SysFileQueryMapper;
import com.omni.scaffolding.modules.system.repository.SysFileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * 上传 MIME 白名单 / 危险类型拒绝。
 */
class FileServiceContentTypeTest {

    private FileService fileService;
    private OmniFileProperties props;
    private FileStorageEngine storageEngine;
    private SysFileRepository fileRepository;
    private FileContentSigner contentSigner;

    @BeforeEach
    void setUp() {
        props = new OmniFileProperties();
        props.setAllowedContentTypes(List.of("image/jpeg", "image/png", "application/pdf", "text/plain"));
        storageEngine = mock(FileStorageEngine.class);
        fileRepository = mock(SysFileRepository.class);
        contentSigner = mock(FileContentSigner.class);
        when(storageEngine.store(any())).thenReturn(new StoredObject("LOCAL", null, "common/demo.jpg"));
        when(fileRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        when(contentSigner.defaultExpireEpoch()).thenReturn(1_700_000_000L);
        when(contentSigner.sign(any(Long.class), any(Long.class))).thenReturn("sig");
        when(contentSigner.buildContentPath(any(Long.class), any(Long.class), any())).thenReturn("/api/system/files/1/content?expire=1&sign=sig");
        fileService = new FileService(
                fileRepository,
                mock(SysFileQueryMapper.class),
                storageEngine,
                contentSigner,
                props);
    }

    @Test
    void rejectsHtmlEvenIfWhitelistedByMistake() {
        props.setAllowedContentTypes(List.of("text/html", "image/jpeg"));
        MockMultipartFile file = new MockMultipartFile(
                "file", "x.html", "text/html", "<script>alert(1)</script>".getBytes());
        assertThrows(BusinessException.class, () -> fileService.upload(file, "common"));
    }

    @Test
    void rejectsSvg() {
        MockMultipartFile file = new MockMultipartFile(
                "file", "x.svg", "image/svg+xml", "<svg xmlns='http://www.w3.org/2000/svg'></svg>".getBytes());
        assertThrows(BusinessException.class, () -> fileService.upload(file, "common"));
    }

    @Test
    void rejectsTypeOutsideWhitelist() {
        MockMultipartFile file = new MockMultipartFile(
                "file", "x.bin", "application/octet-stream", new byte[] {1, 2, 3});
        assertThrows(BusinessException.class, () -> fileService.upload(file, "common"));
    }

    @Test
    void allowsWhitelistedImage() {
        MockMultipartFile file = new MockMultipartFile(
                "file", "a.jpg", "image/jpeg", new byte[] {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF});
        assertDoesNotThrow(() -> fileService.upload(file, "common"));
    }

    @Test
    void emptyWhitelistStillBlocksHtml() {
        props.setAllowedContentTypes(List.of());
        MockMultipartFile file = new MockMultipartFile(
                "file", "x.html", "text/html", "<b>x</b>".getBytes());
        assertThrows(BusinessException.class, () -> fileService.upload(file, "common"));
    }

    @Test
    void fallsBackFromExtensionWhenContentTypeMissing() {
        MockMultipartFile file = new MockMultipartFile(
                "file", "a.jpg", null, new byte[] {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF});
        assertDoesNotThrow(() -> fileService.upload(file, "common"));
    }

    @Test
    void fallsBackFromExtensionWhenOctetStream() {
        props.setAllowedContentTypes(List.of("application/pdf", "image/jpeg"));
        MockMultipartFile file = new MockMultipartFile(
                "file", "doc.pdf", "application/octet-stream", "%PDF-1.4".getBytes());
        assertDoesNotThrow(() -> fileService.upload(file, "common"));
    }

    @Test
    void normalizesImageJpgAlias() {
        MockMultipartFile file = new MockMultipartFile(
                "file", "a.jpg", "image/jpg", new byte[] {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF});
        assertDoesNotThrow(() -> fileService.upload(file, "common"));
    }
}
