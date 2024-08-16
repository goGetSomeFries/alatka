package com.alatka.framework.temp.controller;

import com.alatka.framework.temp.gateway.Test1Gateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/test1")
public class Test1Controller {

    @Autowired
    private Test1Gateway test1Gateway;

    @PostMapping(value = "/t1")
    public String test1(@RequestBody String payload) {
        return test1Gateway.execute(payload);
    }
}
