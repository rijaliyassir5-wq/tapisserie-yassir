package com.tapisserie.service;

import com.tapisserie.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.UUID;

/** Stores uploaded pictures on disk, refusing any other kind of file, and returns their public URL (/uploads/<file>). */
@Service
public class FileStorageService {

    private static final Set<String> HEIC_BRANDS = Set.of("heic", "heix", "mif1");

    private final Path root;

    public FileStorageService(@Value("${app.upload.dir}") String uploadDir) {
        this.root = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.root);
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de créer le dossier d'upload", e);
        }
    }

    public String store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Fichier vide");
        }
        String filename = UUID.randomUUID() + "." + imageExtension(file);
        try {
            Path target = root.resolve(filename).normalize();
            if (!target.startsWith(root)) {
                throw new BadRequestException("Nom de fichier invalide");
            }
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new BadRequestException("Échec de l'enregistrement du fichier: " + e.getMessage());
        }
        // Relative URL; each client (browser / mobile emulator) prepends its own base host.
        return "/uploads/" + filename;
    }

    /**
     * Recognises the picture format from the first bytes of the file. The name and content type
     * are ignored: the sender controls them, and the mobile app names every photo ".jpg".
     */
    private static String imageExtension(MultipartFile file) {
        String header;
        try (InputStream in = file.getInputStream()) {
            // ISO-8859-1 maps each byte to one char, so signatures can be compared as text.
            header = new String(in.readNBytes(12), StandardCharsets.ISO_8859_1);
        } catch (IOException e) {
            throw new BadRequestException("Impossible de lire le fichier");
        }
        if (header.startsWith("\u00FF\u00D8\u00FF")) return "jpg";
        if (header.startsWith("\u0089PNG\r\n\u001A\n")) return "png";
        if (header.startsWith("GIF87a") || header.startsWith("GIF89a")) return "gif";
        if (header.startsWith("RIFF") && header.startsWith("WEBP", 8)) return "webp";
        if (header.startsWith("ftyp", 4) && HEIC_BRANDS.contains(header.substring(8))) return "heic";
        throw new BadRequestException("Seules les images sont acceptées (JPEG, PNG, GIF, WebP ou HEIC)");
    }
}
