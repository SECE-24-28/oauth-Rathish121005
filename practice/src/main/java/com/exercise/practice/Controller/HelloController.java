package com.exercise.practice.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/home")
    public String Hello()
    {
        return "Hello";
    }

    @GetMapping("/getID")
    public String getId(HttpServletRequest request)
    {
        return "Welcome "+request.getRequestedSessionId();
    }


}
