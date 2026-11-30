package com.bibliotech.bibliotech;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HelloController {
    
    @GetMapping("/api/hello")
    public String sayHello(){
        return "Hello from the BiblioTech !";
    }

    @GetMapping("/api/about")
    public String getAbout(){
        return "L'application est une bibliothèque";
    }
}
