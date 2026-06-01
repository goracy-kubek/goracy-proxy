package com.goracy.proxy.state;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.goracy.proxy.state.wrapper.ProxyWrapper;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

public record MainState(List<ProxyWrapper> proxyList) {
    @JsonCreator
    public MainState(@JsonProperty("proxyList") List<ProxyWrapper> proxyList) {
        this.proxyList = Optional.ofNullable(proxyList)
                .map(CopyOnWriteArrayList::new)
                .orElseGet(CopyOnWriteArrayList::new);
    }

    public MainState() {
        this(new CopyOnWriteArrayList<>());
    }

    public List<ProxyWrapper> proxyListCopy() {
        return List.copyOf(proxyList);
    }

    public void addProxy(ProxyWrapper proxyWrapper) {
        proxyList.add(proxyWrapper);
    }

    public void deleteProxy(String proxyTitle) {
        proxyList.removeIf(proxyRenderer -> proxyRenderer.getTitle().equals(proxyTitle));
    }
}
