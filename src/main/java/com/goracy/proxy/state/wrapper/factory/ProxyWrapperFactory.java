package com.goracy.proxy.state.wrapper.factory;

import com.goracy.proxy.entity.ProxyEntity;
import com.goracy.proxy.state.wrapper.ProxyType;
import com.goracy.proxy.state.wrapper.ProxyWrapper;

public interface ProxyWrapperFactory<T extends ProxyWrapper> {
    ProxyType getCurrentProxyType();
    T createProxyComponent(ProxyEntity proxyEntity);
}
