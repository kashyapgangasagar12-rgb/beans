package org.example;

import org.springframework.stereotype.Component;

@Component("bean2")
public class bean2 {
    @Override
    public String toString(){
        return "this from bean2";
    }
}
