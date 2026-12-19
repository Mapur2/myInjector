package org.spring.services;

import org.spring.exceptions.ClassLocationException;
import org.spring.models.Directory;

import java.io.File;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class ClassLocatorForDirectory implements ClassLocator {

    @Override
    public Set<Class<?>> locateClass(Directory directory) throws ClassLocationException {
        Set<Class<?>> locatedClasses = new HashSet<>();

        try {
            File rootDir = new File(directory.getDirectory());
            findInDirectories(rootDir, rootDir, locatedClasses);
        } catch (Exception e) {
            throw new ClassLocationException(e.getMessage(), e);
        }

        return locatedClasses;
    }

    private void findInDirectories(File root, File current, Set<Class<?>> classes) throws ClassLocationException {
        File[] files = current.listFiles();
        if (files == null) {
            return;
        }

        for (File entry : files) {
            if (entry.isDirectory()) {
                // recurse into subdirectory
                findInDirectories(root, entry, classes);
            } else if (entry.isFile() && entry.getName().endsWith(".class")) {
                String className = toClassName(root, entry);
                try {
                    Class<?> clazz = Class.forName(className);
                    classes.add(clazz);
                } catch (ClassNotFoundException | NoClassDefFoundError e) {
                    throw new ClassLocationException("Could not load class: " + className, e);
                }
            }
        }
    }

    private String toClassName(File root, File classFile) {
        Path rootPath = root.toPath();
        Path classPath = classFile.toPath();

        // relative path, e.g. org/spring/services/ClassLocatorForDirectory.class
        String relative = rootPath.relativize(classPath).toString();

        // strip ".class" and convert path separators to dots
        String withoutExtension = relative.substring(0, relative.length() - ".class".length());
        return withoutExtension.replace(File.separatorChar, '.');
    }
}