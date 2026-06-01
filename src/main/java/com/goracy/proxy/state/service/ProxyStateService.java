package com.goracy.proxy.state.service;

import com.goracy.proxy.entity.ProxyEntity;
import com.goracy.proxy.state.wrapper.ProxyWrapper;
import com.vaadin.flow.signals.local.ListSignal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProxyStateService {
    private final MainStateService mainStateService;
    private final ListSignal<ProxyWrapper> proxyCreators = new ListSignal<>();

    public void addProxy(ProxyEntity proxyEntity) {
        mainStateService.createProxy(proxyEntity);
        proxyCreators.insertLast(mainStateService.getLastProxy());
    }

    public void removeProxy(String proxyTitle) {
        mainStateService.deleteProxy(proxyTitle);
        proxyCreators.clear();
        mainStateService.getProxyRenderers()
                .forEach(proxyCreators::insertLast);

    }

    public ListSignal<ProxyWrapper> getProxyRenderers() {
        proxyCreators.clear();
        mainStateService.getProxyRenderers()
                .forEach(proxyCreators::insertLast);
         return proxyCreators;
    }
}
