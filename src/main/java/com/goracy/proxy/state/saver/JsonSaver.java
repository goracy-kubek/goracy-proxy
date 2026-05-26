package com.goracy.proxy.state.saver;

import com.goracy.proxy.exception.StateException;
import com.goracy.proxy.property.SaverProperty;
import com.goracy.proxy.state.MainStateContainer;
import com.goracy.proxy.util.ResourceUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

@Slf4j
@Component
@ConditionalOnProperty(name = "saver.extension", havingValue = "json")
@RequiredArgsConstructor
public class JsonSaver implements Saver {
    private final SaverProperty saverProperty;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper;

    @Override
    public MainStateContainer getState() {
        String filename = saverProperty.getFilenameAndExtension();
        log.debug("Reading from classpath: {}", filename);

        return Optional.ofNullable(filename)
                .map(ResourceUtil::createStateClassPath)
                .map(resourceLoader::getResource)
                .map(this::createJson)
                .orElseThrow(() -> new StateException("Cannot get resource from location: " + filename));
    }

    private MainStateContainer createJson(Resource resource) {
        try {
            if (resource.contentLength() == 0) {
                log.debug("State file is empty, returning default state");
                return new MainStateContainer();
            }

            return objectMapper.readValue(resource.getInputStream(), MainStateContainer.class);
        } catch (IOException e) {
            throw new StateException("Exception during reading resource: " + e.getMessage(), e);
        }
    }

    @Override
    public void saveState(MainStateContainer mainStateContainer) {
        Path path = Paths.get(ResourceUtil.RESOURCE_PATH, saverProperty.getFilenameAndExtension());
        objectMapper.writeValue(path.toFile(), mainStateContainer);

        log.info("State saved and cached");
    }
}
