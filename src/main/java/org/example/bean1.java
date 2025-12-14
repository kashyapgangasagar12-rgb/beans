package org.example;

import org.springframework.stereotype.Component;

@Component("bean1")
public class bean1 {
    @Override
    public String toString(){
        return "this is from bean1";
    }
}
