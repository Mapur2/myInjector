package org.spring.test.java;

import org.spring.annotations.Autowired;
import org.spring.annotations.Bean;
import org.spring.annotations.Service;

@Service
public class TestService {

    TestService(){
        System.out.println("From autowired constructor");
    }

    @Autowired
    TestService(String message){
        System.out.println(message);
    }

    @Bean
    public String getName(){
        return "name";
    }
}
