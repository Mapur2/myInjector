package org.spring.models;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.*;

//contains the Details of an annotated class

public class ServiceDetails {

    private Class<?> serviceType;
    private Annotation annotation;
    private Constructor<?> targetContructor;

    private Object instance;
    private Method postConstructMethod;
    private Method preDestroyMethod;

    private Method[] beans;

    public Class<?> getServiceType() {
        return serviceType;
    }

    public ServiceDetails(){
        this.dependentServices = new ArrayList<>();
    }

    public ServiceDetails(Class<?> serviceType, Annotation annotation, Constructor<?> targetContructor, Method postConstructMethod, Method preDestroyMethod, Method[] beans) {
        this();
        this.serviceType = serviceType;
        this.annotation = annotation;
        this.targetContructor = targetContructor;
        this.postConstructMethod = postConstructMethod;
        this.preDestroyMethod = preDestroyMethod;
        this.beans = beans;
    }

    private List<ServiceDetails> dependentServices;

    public void setServiceType(Class<?> serviceType) {
        this.serviceType = serviceType;
    }

    public Annotation getAnnotation() {
        return annotation;
    }

    public void setAnnotation(Annotation annotation) {
        this.annotation = annotation;
    }

    public Constructor<?> getTargetContructor() {
        return targetContructor;
    }

    public void setTargetContructor(Constructor<?> targetContructor) {
        this.targetContructor = targetContructor;
    }

    public Object getInstance() {
        return instance;
    }

    public void setInstance(Object instance) {
        this.instance = instance;
    }

    public Method getPostConstructMethod() {
        return postConstructMethod;
    }

    public void setPostConstructMethod(Method postConstructMethod) {
        this.postConstructMethod = postConstructMethod;
    }

    public Method getPreDestroyMethod() {
        return preDestroyMethod;
    }

    public void setPreDestroyMethod(Method preDestroyMethod) {
        this.preDestroyMethod = preDestroyMethod;
    }

    public Method[] getBeans() {
        return beans;
    }

    public void setBeans(Method[] beans) {
        this.beans = beans;
    }

    public List<ServiceDetails> getDependentServices(){
        return Collections.unmodifiableList(this.dependentServices);
    }
    public void addDependencies(ServiceDetails serviceDetails){
        this.dependentServices.add(serviceDetails);
    }

    //Service details object must be unique, as we are going to store in a set, so to make uniquely identifiable we will override hashcode
    @Override
    public int hashCode() {
        if(this.serviceType == null){
            return super.hashCode();
        }
        return this.serviceType.hashCode();
    }

    @Override
    public String toString() {
        return "ServiceDetails{" +
                "serviceType=" + serviceType +
                ", annotation=" + annotation +
                ", targetContructor=" + targetContructor +
                ", instance=" + instance +
                ", postConstructMethod=" + postConstructMethod +
                ", preDestroyMethod=" + preDestroyMethod +
                ", beans=" + Arrays.toString(beans) +
                ", dependentServices=" + dependentServices +
                '}';
    }
}