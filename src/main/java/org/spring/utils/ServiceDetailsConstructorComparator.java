package org.spring.utils;

import org.spring.models.ServiceDetails;

import java.util.Comparator;

public class ServiceDetailsConstructorComparator implements Comparator<ServiceDetails> {

    @Override
    public int compare(ServiceDetails a, ServiceDetails b) {
        return  Integer.compare(a.getTargetContructor().getParameterCount(),
                b.getTargetContructor().getParameterCount());
    }

}
