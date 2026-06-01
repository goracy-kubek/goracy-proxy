package com.goracy.proxy.state.wrapper.factory;

import com.goracy.proxy.entity.ProxyEntity;
import com.goracy.proxy.state.wrapper.ProxyType;
import com.goracy.proxy.state.wrapper.RestProxyWrapper;
import com.vaadin.flow.spring.annotation.SpringComponent;
import lombok.RequiredArgsConstructor;

@SpringComponent
@RequiredArgsConstructor
public class RestProxyWrapperFactory implements ProxyWrapperFactory<RestProxyWrapper> {
    @Override
    public ProxyType getCurrentProxyType() {
        return ProxyType.REST;
    }

    public RestProxyWrapper createProxyComponent(ProxyEntity proxyEntity) {
        return new RestProxyWrapper(proxyEntity);
    }
}
