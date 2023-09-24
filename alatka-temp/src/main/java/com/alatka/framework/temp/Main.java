package com.alatka.framework.temp;

import com.alatka.framework.temp.service.TempService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(TempService.class);
        TempService service = applicationContext.getBean(TempService.class);
        service.execute();
    }
}
