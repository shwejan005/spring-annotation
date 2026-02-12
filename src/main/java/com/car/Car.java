package com.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.engine.Engine;

@Component
public class Car {

    @Autowired
    @Qualifier("dieselEngine")
    private Engine engine;

    public void drive() {
        engine.start();
        System.out.println("Car is moving...");
    }
}
