package org.spring.services;

import org.spring.annotations.*;
import org.spring.config.configurations.CustomAnnotationsConfiguration;
import org.spring.models.ServiceDetails;
import org.spring.utils.ServiceDetailsConstructorComparator;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

//Main Annotation Processor
public class ServicesScanningServiceImpl implements ServicesScanningService{
    private final CustomAnnotationsConfiguration customAnnotationsConfiguration;

    public ServicesScanningServiceImpl(CustomAnnotationsConfiguration customAnnotationsConfiguration) {
        this.customAnnotationsConfiguration = customAnnotationsConfiguration;
    }

    @Override
    public Set<ServiceDetails> mapServices(Set<Class<?>> locatedClasses) {
        Set<ServiceDetails> serviceDetailsStorage = new HashSet<>();
        final Set<Class<? extends Annotation>> customServiceAnnotation = customAnnotationsConfiguration.getCustomServiceAnnotations();
        customServiceAnnotation.add(Service.class);
        //Process located classes
        for(Class<?> cls:locatedClasses){
            //skipInterfaces
            if(cls.isInterface()) continue;
            for(Annotation annotation: cls.getAnnotations()) {
                if(customServiceAnnotation.contains(annotation.annotationType())) {

                    ServiceDetails serviceDetail = new ServiceDetails(
                            cls,
                            annotation,
                            this.findSuitableConstructor(cls),
                            this.findVoidMethodsWithZeroParamsAndAnnotations(PostConstruct.class, cls),
                            this.findVoidMethodsWithZeroParamsAndAnnotations(PreDestroy.class, cls),
                            this.findBeans(cls)
                    );
                    serviceDetailsStorage.add(serviceDetail);
                }
            }
        }

        return serviceDetailsStorage.stream()
                .sorted(new ServiceDetailsConstructorComparator())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }


    //Find the constructor and prioritize the Autowired constructor or else return the first constructor
    private Constructor<?> findSuitableConstructor(Class<?> cls){
        for (Constructor<?> clsDeclaredConstructor : cls.getDeclaredConstructors()) {
            if(clsDeclaredConstructor.isAnnotationPresent(Autowired.class)){
                clsDeclaredConstructor.setAccessible(true);
                return clsDeclaredConstructor;
            }
        }
        return cls.getDeclaredConstructors()[0];
    }

    //Find PostConstruct and PreDestroy methods
    private Method findVoidMethodsWithZeroParamsAndAnnotations(Class<? extends Annotation> a
    ,Class<?> cls){

        for (Method declaredMethod : cls.getDeclaredMethods()) {
            if(declaredMethod.getParameterCount()== 0 && (declaredMethod.getReturnType()==void.class || declaredMethod.getReturnType()==Void.class) && declaredMethod.isAnnotationPresent(a)){
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
        return null;
    }

    // find the methods having Bean Annotation
    private Method[] findBeans(Class<?> clazz){
        Set<Class<?extends Annotation>> beanAnnotations = this.customAnnotationsConfiguration.getCustomBeanAnnotations();
        beanAnnotations.add(Bean.class);
        Set<Method> beanMethods = new HashSet<>();

        for (Method method : clazz.getDeclaredMethods()) {
            if(method.getParameterCount()==0 &&( method.getReturnType()==void.class || method.getReturnType()==Void.class)) continue;

            for(var beanAnnotation: beanAnnotations){
                if(method.isAnnotationPresent(beanAnnotation))
                    beanMethods.add(method);
                method.setAccessible(true);
            }
        }

        return beanMethods.toArray(Method[]::new);
    }
}
