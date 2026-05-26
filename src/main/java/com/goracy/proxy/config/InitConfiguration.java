package com.goracy.proxy.config;

import com.goracy.proxy.state.MainStateContainer;
import com.goracy.proxy.state.saver.Saver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InitConfiguration {
    @Bean
    public MainStateContainer mainStateContainer(Saver saver) {
        return saver.getState();
    }
}
