package br.com.nb.controllers;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nb.model.Greeting;

@RestController
public class GreetingController {
    
    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    //localhoste:8080/greeting?name=world
    @RequestMapping("/greeting")
    public Greeting greeting(@RequestParam(value="name", defaultValue="world") String name) {
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }
    
}
