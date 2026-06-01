package com.goracy.proxy.view.composite;

import com.goracy.proxy.state.service.ProxyStateService;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.UIScope;

@SpringComponent
@UIScope
public class BodyViewComposite extends Composite<VerticalLayout> {

    public BodyViewComposite(ProxyStateService proxyStateService) {
        VerticalLayout proxyRenders = new VerticalLayout();

        proxyRenders.bindChildren(
                proxyStateService.getProxyRenderers(),
                wrapper -> wrapper.peek().render(proxyStateService::removeProxy)
        );

        getContent().add(proxyRenders);
    }
}
