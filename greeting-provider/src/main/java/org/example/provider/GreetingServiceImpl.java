package org.example.provider;

import org.example.api.GreetingService;

public class GreetingServiceImpl implements GreetingService {

    @Override
    public String greet(String name) {
        return "Hello " + name + " from Provider Bundle!";
    }
}
