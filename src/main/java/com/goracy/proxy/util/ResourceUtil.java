package com.goracy.proxy.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ResourceUtil {
    public static final String RESOURCE_PATH = "src/main/resources";

    public static String createStateClassPath(String filename) {
        return String.format("classpath:state/%s", filename);
    }
}
