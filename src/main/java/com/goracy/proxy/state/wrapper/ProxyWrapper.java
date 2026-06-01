package com.goracy.proxy.state.wrapper;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.goracy.proxy.view.component.RestProxyComponent;

import java.util.function.Consumer;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = RestProxyWrapper.class, name = "REST"),
        @JsonSubTypes.Type(value = RestProxyWrapper.class, name = "KAFKA")
})
public interface ProxyWrapper {
    RestProxyComponent render(Consumer<String> onDelete);
    String getTitle();
}
