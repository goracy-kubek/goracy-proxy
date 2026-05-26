package com.goracy.proxy.view;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class RoutingComponent extends Composite<VerticalLayout> {
    private final TextField textField = new TextField();

    public RoutingComponent(String proxyName) {
        getContent()
                .add(
                    new H3(proxyName),
                    proxyingUrl()
                );
    }

    private HorizontalLayout proxyingUrl() {
        return new HorizontalLayout(
                new Text("URL for proxying:"),
                textField
        );
    }
}
