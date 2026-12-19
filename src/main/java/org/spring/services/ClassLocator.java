package org.spring.services;

import org.spring.exceptions.ClassLocationException;
import org.spring.models.Directory;

import java.util.Set;

public interface ClassLocator {
    Set<Class<?>> locateClass(Directory directory) throws ClassLocationException;
}
