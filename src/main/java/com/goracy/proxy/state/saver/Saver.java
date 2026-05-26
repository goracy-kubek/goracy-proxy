package com.goracy.proxy.state.saver;

import com.goracy.proxy.state.MainStateContainer;

public interface Saver {
    MainStateContainer getState();
    void saveState(MainStateContainer mainStateContainer);
}
