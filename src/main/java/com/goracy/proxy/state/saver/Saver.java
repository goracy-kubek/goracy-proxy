package com.goracy.proxy.state.saver;

import com.goracy.proxy.state.MainState;

public interface Saver {
    MainState loadState();
    void saveState(MainState mainState);
}
