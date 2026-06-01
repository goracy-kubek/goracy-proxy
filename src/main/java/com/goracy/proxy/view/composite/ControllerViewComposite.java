package com.goracy.proxy.view.composite;

import com.goracy.proxy.entity.ProxyEntity;
import com.goracy.proxy.state.wrapper.ProxyType;
import com.goracy.proxy.state.service.ProxyStateService;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.UIScope;

@SpringComponent
@UIScope
public class ControllerViewComposite extends Composite<VerticalLayout> {
    private final transient ProxyStateService proxyStateService;

    private final TextField textField;
    private final Select<ProxyType> typeSelector;

    public ControllerViewComposite(ProxyStateService proxyStateService) {
        this.proxyStateService = proxyStateService;
        textField = getTextField();
        typeSelector = getTypeSelector();

        getContent().add(getRow(textField, typeSelector));
        getContent().setPadding(true);
    }

    private HorizontalLayout getRow(
            TextField textField,
            Select<ProxyType> typeSelector
    ) {
        HorizontalLayout row = new HorizontalLayout(textField, typeSelector, getAddProxyButton());
        row.setAlignItems(FlexComponent.Alignment.END);
        row.setWidthFull();
        row.setSpacing(true);

        return row;
    }

    private TextField getTextField() {
        var text = new TextField("Name");
        text.setPlaceholder("Enter name...");

        return text;
    }

    private Select<ProxyType> getTypeSelector() {
        var select = new Select<ProxyType>();
        select.setLabel("Type");
        select.setItems(ProxyType.values());
        select.setValue(ProxyType.REST);

        return select;
    }

    private Button getAddProxyButton() {
        var button = new Button("Add Proxy");
        button.addClickListener(this::onAddProxy);

        return button;
    }

    private void onAddProxy(ClickEvent<Button> event) {
        if (isInvalid()) return;

        proxyStateService.addProxy(ProxyEntity.from(typeSelector.getValue(), textField.getValue()));

        textField.clear();
    }

    private boolean isInvalid() {
        String name = textField.getValue();
        ProxyType type = typeSelector.getValue();

        if (name == null || name.isBlank()) {
            Notification.show("Name is required", 3000, Notification.Position.TOP_CENTER);
            return true;
        }

        if (type == null) {
            Notification.show("Type is required", 3000, Notification.Position.TOP_CENTER);
            return true;
        }

        return false;
    }
}