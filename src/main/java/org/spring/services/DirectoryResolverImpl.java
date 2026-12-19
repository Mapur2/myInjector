package org.spring.services;

import org.spring.enums.DirectoryType;
import org.spring.models.Directory;

public class DirectoryResolverImpl implements  DirectoryResolver{
    private final String JAR_FILE_EXTENSION = ".jar";

    @Override
    public Directory resolveDirectory(Class<?> startupClass) {
        String dir = this.getDirectory(startupClass);
        return new Directory(dir,this.getDirectoryType(dir));
    }

    private String getDirectory(Class<?> cls){
        return cls.getProtectionDomain().getCodeSource().getLocation().getFile();
    }

    private DirectoryType getDirectoryType(String directory){
        if(directory.endsWith(JAR_FILE_EXTENSION))
            return DirectoryType.JAR_FILE;
        return DirectoryType.DIRECTORY;
    }
}
