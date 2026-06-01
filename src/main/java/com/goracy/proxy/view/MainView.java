package com.goracy.proxy.view;

import com.goracy.proxy.view.composite.BodyViewComposite;
import com.goracy.proxy.view.composite.ControllerViewComposite;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Goracy Proxy")
public class MainView extends VerticalLayout {
    public MainView(ControllerViewComposite controllerViewComposite, BodyViewComposite bodyViewComposite) {
        add(controllerViewComposite);
        add(bodyViewComposite);
    }
}