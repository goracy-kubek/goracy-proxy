package com.goracy.proxy.view.component;

import com.goracy.proxy.entity.ProxyEntity;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import java.util.function.Consumer;

public class RestProxyComponent extends ProxyComponent {
    private final H3 textField = new H3();

    public RestProxyComponent(ProxyEntity proxyEntity) {
        this.textField.setText(proxyEntity.title());

        getContent()
                .add(
                    textField,
                    proxyingUrl(),
                    deleteButton(proxyEntity.onDeleteByTitle())
                );
    }

    private Button deleteButton(Consumer<String> onDelete) {
        Button button = new Button("Remove");
        button.addClickListener(_ -> onDelete.accept(textField.getText()));

        return button;
    }

    private HorizontalLayout proxyingUrl() {
        return new HorizontalLayout(
                new Text("URL for proxying:"),
                textField
        );
    }
}
