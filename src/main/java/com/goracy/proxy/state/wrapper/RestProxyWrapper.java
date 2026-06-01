package com.goracy.proxy.state.wrapper;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.goracy.proxy.entity.ProxyEntity;
import com.goracy.proxy.view.component.RestProxyComponent;

import java.util.function.Consumer;

public class RestProxyWrapper implements ProxyWrapper {

    @JsonIgnore
    private final ProxyEntity proxyEntity;

    @JsonCreator
    public RestProxyWrapper(
            @JsonProperty("title") String title,
            @JsonProperty("type") ProxyType type
    ) {
        this.proxyEntity = ProxyEntity.from(type, title);
    }

    public RestProxyWrapper(ProxyEntity proxyEntity) {
        this.proxyEntity = proxyEntity;
    }

    @Override
    @JsonIgnore
    public RestProxyComponent render(Consumer<String> onDelete) {
        return new RestProxyComponent(proxyEntity.withOnDeleteByTitle(onDelete));
    }

    @Override
    public String getTitle() {
        return proxyEntity.title();
    }
}