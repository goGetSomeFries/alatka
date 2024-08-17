package com.alatka.framework.tool.controller;

import com.alatka.framework.tool.gateway.TestGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/test1")
public class TestController {

    @Autowired
    private TestGateway testGateway;

    @PostMapping(value = "/t1")
    public String test1(@RequestBody String payload) {
        return testGateway.execute(payload);
    }
}
