package org.example;

import org.springframework.stereotype.Component;

@Component("bean3")
public class bean3 {
    @Override
    public String toString(){
        return "this is from bean3";
    }
}
