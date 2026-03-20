package qrcodeapi;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final QrCodeService qrCodeService;

    public ApiController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/health")
    @ResponseStatus(HttpStatus.OK)
    public void health() {
    }

    @GetMapping("/qrcode")
    public ResponseEntity<byte[]> qrCode(@Valid @ModelAttribute QrCodeRequest request) {

        String contents = request.getContents();
        int size = request.getSize();
        ErrorCorrectionLevel correction = request.getCorrection();
        ImageType type = request.getType();

        BufferedImage qrCode = qrCodeService.generateQrCode(contents, size, correction);

        try (var stream = new ByteArrayOutputStream()) {
            ImageIO.write(qrCode, type.name(), stream);
            return ResponseEntity.ok()
                    .contentType(type.mediaType())
                    .body(stream.toByteArray());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBindException(BindException exception) {

        var binding = exception.getBindingResult();

        if (binding.hasFieldErrors("contents")) {
            return new ErrorResponse("Contents cannot be null or blank");
        }

        if (binding.hasFieldErrors("size")) {
            return new ErrorResponse("Image size must be between 150 and 350 pixels");
        }

        if (binding.hasFieldErrors("correction")) {
            return new ErrorResponse("Permitted error correction levels are L, M, Q, H");
        }

        if (binding.hasFieldErrors("type")) {
            return new ErrorResponse("Only png, jpeg and gif image types are supported");
        }

        return new ErrorResponse("Bad request");
    }
}

