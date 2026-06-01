package com.goracy.proxy.util;

import lombok.experimental.UtilityClass;

import java.nio.file.Path;

@UtilityClass
public class StateUtils {
    private static final String FOLDER = "./state";

    public static Path getStatePath(String filename) {
        return Path.of(FOLDER, filename);
    }
}
