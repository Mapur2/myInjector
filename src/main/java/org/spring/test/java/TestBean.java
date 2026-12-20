package org.spring.test.java;

import org.spring.annotations.Bean;
import org.spring.annotations.PostConstruct;
import org.spring.annotations.PreDestroy;
import org.spring.annotations.Service;

@Service
public class TestBean {
    @PostConstruct
    public void onInit(int sdads){

    }

    @PreDestroy
    public String  onDestroy(){
        return null;
    }

}
