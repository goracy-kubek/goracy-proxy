package com.goracy.proxy.entity;

import com.goracy.proxy.state.wrapper.ProxyType;
import lombok.*;

import java.util.function.Consumer;

@With
public record ProxyEntity(ProxyType type, String title, Consumer<String> onDeleteByTitle) {
    public static ProxyEntity from(ProxyType type, String title) {
        return new ProxyEntity(type, title, null);
    }
}
