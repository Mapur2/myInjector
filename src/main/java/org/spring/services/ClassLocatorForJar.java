package org.spring.services;

import org.spring.exceptions.ClassLocationException;
import org.spring.models.Directory;

import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class ClassLocatorForJar implements ClassLocator{
    @Override
    public Set<Class<?>> locateClass(Directory directory) throws ClassLocationException {
        //Make a set of  located classes
        Set<Class<?>> locatedClasses = new HashSet<>();

        //enumerate the classes

        try (JarFile jars = new JarFile(new File(directory.getDirectory()))){
            Enumeration<JarEntry> entries =  jars.entries();
            while(entries.hasMoreElements()){
                JarEntry  j = entries.nextElement();
                if(!j.getName().endsWith(".class")) continue;

                String path = j.getName();
                //Remove .class and replace '/' and '\' with '.'
                String className = path
                        .replaceAll(".class","")
                        .replaceAll("/",".")
                        .replaceAll("\\\\",".");
//                System.out.println(className);

                //add the class in the set
                locatedClasses.add(Class.forName(className));
            }
        } catch (IOException | ClassNotFoundException   e) {
            throw new ClassLocationException(e.getMessage(), e);
        }

        return locatedClasses;
    }
}
