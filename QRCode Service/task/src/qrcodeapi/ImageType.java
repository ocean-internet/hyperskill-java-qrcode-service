package qrcodeapi;

import org.springframework.http.MediaType;

public enum ImageType {
    png(MediaType.IMAGE_PNG),
    jpeg(MediaType.IMAGE_JPEG),
    gif(MediaType.IMAGE_GIF);

    private final MediaType mediaType;

    ImageType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    public MediaType mediaType() {
        return mediaType;
    }
}
