package qrcodeapi;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToImageTypeConverter implements Converter<String, ImageType> {

    @Override
    public ImageType convert(String source) {
        try {
            return ImageType.valueOf(source.toUpperCase());
        } catch (IllegalArgumentException __) {
            return null;
        }
    }
}
