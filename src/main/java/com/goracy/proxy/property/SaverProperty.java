package com.goracy.proxy.property;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@AllArgsConstructor
@ConfigurationProperties("saver")
public class SaverProperty {
    private final String filename;
    private final String extension;
    
    public String getFilenameAndExtension() {
        return String.format("%s.%s", filename, extension);
    }
}