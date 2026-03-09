package com.springboot.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("docker")
public class DockerTestController {

    @GetMapping("getName")
    public String getName(){
        return "I'm Joshna Mary";
    }

    @GetMapping("hi")
    public String hi(){
        return "Hi Joshna";
    }

    @GetMapping("hello")
    public String hello(){
        return "Hello Joshna";
    }

    @GetMapping("bye")
    public String bye(){
        return "Bye Joshna";
    }
}
