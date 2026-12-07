package platform.modules.admin.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Admin signature upload.
 *
 * NOTE: this endpoint used to live inside the old GlobalExceptionHandler
 * (@ControllerAdvice) which was a layering violation - controllers belong in
 * the module's controller package, not inside error-handling infrastructure.
 */
@RestController
@RequestMapping("/api/admin")
public class SignatureController {

    @PostMapping("/signature/upload")
    public ResponseEntity<?> uploadSignature(@RequestParam("image") MultipartFile file)
            throws IOException {

        String uploadDir = "src/main/resources/static/images/";
        Path path = Paths.get(uploadDir + "signature.png");

        Files.createDirectories(path.getParent());
        Files.write(path, file.getBytes());

        return ResponseEntity.ok().body(
                Map.of("status", "success", "protocol", "SIGNATURE_SYNCED"));
    }
}