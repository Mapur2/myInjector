package org.spring;

import org.spring.config.MyInjectorConfig;
import org.spring.enums.DirectoryType;
import org.spring.models.Directory;
import org.spring.services.*;

import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MyInjector {
    public static void main(String[] args) {
        run(MyInjector.class);
    }

    public static void run(Class<?> startupClass){
        run(startupClass, new MyInjectorConfig());
    }

    public static void run(Class<?> startupClass, MyInjectorConfig injector){
        System.out.println("Dir is ");
        DirectoryResolver resolver = new DirectoryResolverImpl();
        Directory directoryType = resolver.resolveDirectory(startupClass);

        ClassLocator classLocator = new ClassLocatorForJar();
        if(directoryType.getDirectoryType()==DirectoryType.DIRECTORY)
            classLocator  = new ClassLocatorForDirectory();

        Set<Class<?>> classes = classLocator.locateClass(directoryType);
        System.out.println(classes);
    }
}
