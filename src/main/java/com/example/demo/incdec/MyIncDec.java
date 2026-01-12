package com.example.demo.incdec;

import org.springframework.stereotype.Component;

@Component
public class MyIncDec implements IncDec {

    private int x = 0;

    @Override
    public void increment() {
        x++;
    }

    @Override
    public void decrement() {
        x--;
    }
}