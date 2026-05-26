package com.goracy.proxy.view;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Goracy Proxy")
public class MainView extends VerticalLayout {
    public MainView() {
        add(new RoutingComponent("Proxy 1"));
    }
}