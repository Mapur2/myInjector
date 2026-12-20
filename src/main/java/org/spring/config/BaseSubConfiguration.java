package org.spring.config;

public abstract class BaseSubConfiguration {
    private  final MyInjectorConfig parentConfig;

    protected BaseSubConfiguration(MyInjectorConfig parentConfig) {
        this.parentConfig = parentConfig;
    }

    public  MyInjectorConfig  and(){
        return this.parentConfig;
    }
}
