package org.spring.config;

import org.spring.config.configurations.CustomAnnotationsConfiguration;

public class MyInjectorConfig {

    private final CustomAnnotationsConfiguration annotations;

    public MyInjectorConfig() {
        this.annotations = new CustomAnnotationsConfiguration(this);
    }

    public CustomAnnotationsConfiguration annotations(){
        return  this.annotations;
    }

    public MyInjectorConfig build(){
        return  this;
    }

}
