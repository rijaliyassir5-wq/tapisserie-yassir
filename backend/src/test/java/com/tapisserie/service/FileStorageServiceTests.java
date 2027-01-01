package com.tapisserie.service;

import com.tapisserie.exception.BadRequestException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HexFormat;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** The file's content decides whether it is a picture, never the name or type the sender gives. */
class FileStorageServiceTests {

    @TempDir Path dir;
    private FileStorageService storage;

    @BeforeEach
    void setUp() {
        storage = new FileStorageService(dir.toString());
    }

    /** The mobile app names every upload "photo_x.jpg", whatever its real format. */
    @ParameterizedTest
    @CsvSource({
            "jpg,  FFD8FFE000104A464946000101",
            "png,  89504E470D0A1A0A0000000D49484452",
            "gif,  474946383961010001000000",
            "webp, 524946461A000000574542505650384C",
            "heic, 00000018667479706865696300000000",
            "heic, 00000018667479706D69663100000000"
    })
    void storesPicturesUnderTheirRealFormat(String extension, String hex) throws IOException {
        byte[] content = HexFormat.of().parseHex(hex);

        String url = storage.store(upload("photo_1.jpg", content));

        assertThat(url).matches("/uploads/[0-9a-f-]{36}\\." + extension);
        assertThat(dir.resolve(url.substring("/uploads/".length()))).hasBinaryContent(content);
    }

    @Test
    void ignoresADangerousNameOnARealPicture() {
        byte[] jpeg = HexFormat.of().parseHex("FFD8FFE000104A464946000101");
        assertThat(storage.store(upload("page.html", jpeg))).endsWith(".jpg");
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "<html><script>alert(1)</script></html>",
            "<svg xmlns='http://www.w3.org/2000/svg' onload='alert(1)'/>",
            "%PDF-1.7 some document",
            "RIFF0000WAVEfmt ",
            "0000ftypisom0000",
            "x"
    })
    void rejectsAnythingElseEvenWhenNamedJpg(String content) throws IOException {
        assertThatThrownBy(() -> storage.store(upload("photo.jpg", content.getBytes(StandardCharsets.UTF_8))))
                .isInstanceOf(BadRequestException.class);
        try (var files = Files.list(dir)) {
            assertThat(files).isEmpty();
        }
    }

    private MockMultipartFile upload(String name, byte[] content) {
        return new MockMultipartFile("file", name, "image/*", content);
    }
}
