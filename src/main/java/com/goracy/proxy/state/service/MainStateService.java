package com.goracy.proxy.state.service;

import com.goracy.proxy.entity.ProxyEntity;
import com.goracy.proxy.state.MainState;
import com.goracy.proxy.state.wrapper.ProxyWrapper;
import com.goracy.proxy.state.wrapper.ProxyType;
import com.goracy.proxy.state.wrapper.factory.ProxyWrapperFactory;
import com.goracy.proxy.state.saver.processor.SaveState;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class MainStateService {
    private final MainState mainState;
    private final Map<ProxyType, ProxyWrapperFactory<?>> proxyRendererFactoryMap;

    public MainStateService(MainState mainState, List<ProxyWrapperFactory<?>> proxyRendererFactories) {
        this.mainState = mainState;
        this.proxyRendererFactoryMap = proxyRendererFactories.stream()
                .collect(Collectors.toUnmodifiableMap(ProxyWrapperFactory::getCurrentProxyType, Function.identity()));
    }

    @SaveState
    public void createProxy(ProxyEntity proxyEntity) {
        Optional.ofNullable(proxyRendererFactoryMap.get(proxyEntity.type()))
                .map(factory -> factory.createProxyComponent(proxyEntity))
                .ifPresent(mainState::addProxy);
    }

    @SaveState
    public void deleteProxy(String proxyTitle) {
        mainState.deleteProxy(proxyTitle);
    }

    public List<ProxyWrapper> getProxyRenderers() {
        return mainState.proxyListCopy();
    }

    public ProxyWrapper getLastProxy() {
        return getProxyRenderers().getLast();
    }
}
