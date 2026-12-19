package org.spring.services;

import org.spring.models.Directory;

public interface DirectoryResolver {

    Directory resolveDirectory(Class<?> startupClass);
}
