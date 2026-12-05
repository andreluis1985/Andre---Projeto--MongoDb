
package com.andreluis.workshopmongo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class WorkshopmongoApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(WorkshopmongoApplication.class, args);

       
    }
}
