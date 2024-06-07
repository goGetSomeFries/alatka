package com.alatka.framework.temp.controller;

import com.alatka.messages.context.MessageDefinitionContext;
import com.alatka.messages.definition.DatabaseMessageDefinitionBuilder;
import com.alatka.messages.definition.FixedDatabaseMessageDefinitionBuilder;
import com.alatka.messages.definition.IsoDatabaseMessageDefinitionBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private DataSource dataSource;

    @GetMapping(value = "/t1")
    public String test1() {
//        DatabaseMessageDefinitionBuilder builder = new FixedDatabaseMessageDefinitionBuilder(dataSource);
//        builder.build();
        new IsoDatabaseMessageDefinitionBuilder(dataSource).build();
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        return "OK";
    }
}
