package qrcodeapi;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class QrCodeRequest {

    @NotBlank
    private String contents;

    @Min(150)
    @Max(350)
    private Integer size = 250;

    private ErrorCorrectionLevel correction = ErrorCorrectionLevel.L;

    private ImageType type = ImageType.png;

    public String getContents() {
        return contents;
    }

    public void setContents(String contents) {
        this.contents = contents;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public ErrorCorrectionLevel getCorrection() {
        return correction;
    }

    public void setCorrection(String correction) {
        this.correction = ErrorCorrectionLevel.valueOf(correction);
    }

    public ImageType getType() {
        return type;
    }

    public void setType(String type) {
        this.type = ImageType.valueOf(type);
    }
}
