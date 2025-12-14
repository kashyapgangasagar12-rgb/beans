package org.example.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class control {
    @Autowired
    public ApplicationContext applicationContext;
    @GetMapping("/beans")
    public String getAllbean(){
        StringBuilder result=new StringBuilder();
        String[] data= applicationContext.getBeanDefinitionNames();
        for(String s:data){
            result.append(s).append("\n");
        }
        return result.toString();
    }
    @GetMapping("/bean1")
    public String getBean1(){
        return applicationContext.getBean("bean1").toString();
    }
    @GetMapping("/bean2")
    public String getBean2(){
        return applicationContext.getBean("bean2").toString();
    }
    @GetMapping("/bean3")
    public String getBean3(){
        return applicationContext.getBean("bean3").toString();
    }

}
