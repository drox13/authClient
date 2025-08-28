package com.dro.authclient.controllers;

import com.dro.authclient.models.Message;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
public class AppController {

    //read and write
    @GetMapping("/list")
    public List<Message> list(){
        return Collections.singletonList(new Message("Test List"));
    }

    // write (admi)
    @PostMapping("/create")
    public Message create(@RequestBody Message message){
        System.out.println("mensaje guardado: " + message);
        return message;
    }

    //read and write (permitida para todos
    @GetMapping("/authorized")
    public Map<String, String> authorized(@RequestParam String code){
        return Collections.singletonMap("code", code);
    }
}
