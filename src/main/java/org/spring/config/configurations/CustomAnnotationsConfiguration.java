package org.spring.config.configurations;

import org.spring.config.BaseSubConfiguration;
import org.spring.config.MyInjectorConfig;


import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CustomAnnotationsConfiguration extends BaseSubConfiguration {

    private final Set<Class<? extends Annotation>> customServiceAnnotations;
    private final Set<Class<? extends Annotation>> customBeanAnnotations;
    public CustomAnnotationsConfiguration(MyInjectorConfig parentConfig) {
        super(parentConfig);
        this.customBeanAnnotations = new HashSet<>();
        this.customServiceAnnotations = new HashSet<>();
    }

    public CustomAnnotationsConfiguration addCustomServiceAnnotation(Class<? extends Annotation> annotation){
        this.customServiceAnnotations.add(annotation);
        return  this;
    }

    public CustomAnnotationsConfiguration addCustomServiceAnnotations(Class<?extends Annotation>... annotation){
        this.customServiceAnnotations.addAll(Arrays.asList(annotation));
        return this;
    }

    public CustomAnnotationsConfiguration addCustomBeanAnnotation(Class<? extends Annotation> annotation){
        this.customBeanAnnotations.add(annotation);
        return  this;
    }

    public CustomAnnotationsConfiguration addCustomBeanAnnotations(Class<?extends Annotation>... annotation){
        this.customBeanAnnotations.addAll(Arrays.asList(annotation));
        return this;
    }

    public Set<Class<? extends Annotation>> getCustomServiceAnnotations() {
        return customServiceAnnotations;
    }

    public Set<Class<? extends Annotation>> getCustomBeanAnnotations() {
        return customBeanAnnotations;
    }
}
