package com.goracy.proxy.state.saver;

import com.goracy.proxy.exception.StateException;
import com.goracy.proxy.property.SaverProperty;
import com.goracy.proxy.state.MainState;
import com.goracy.proxy.util.StateUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.Optional;

@Slf4j
@Component
@ConditionalOnProperty(name = "saver.extension", havingValue = "json")
@RequiredArgsConstructor
public class JsonSaver implements Saver {
    private final SaverProperty saverProperty;
    private final ObjectMapper objectMapper;

    @Override
    public MainState loadState() {
        String filename = saverProperty.getFilenameAndExtension();
        log.debug("Reading from file: {}", filename);

        return Optional.ofNullable(filename)
                .map(StateUtils::getStatePath)
                .map(this::extractState)
                .orElseThrow(() -> new StateException("Cannot get resource from file: " + filename));
    }

    private MainState extractState(Path path) {
        return Optional.ofNullable(path)
                .map(Path::toFile)
                .filter(it -> it.length() > 0)
                .map(file -> objectMapper.readValue(file, MainState.class))
                .orElseGet(MainState::new);
    }

    @Override
    public void saveState(MainState mainState) {
        Optional.ofNullable(saverProperty)
                .map(SaverProperty::getFilenameAndExtension)
                .map(StateUtils::getStatePath)
                .ifPresent(path -> objectMapper.writeValue(path.toFile(), mainState));
    }
}
