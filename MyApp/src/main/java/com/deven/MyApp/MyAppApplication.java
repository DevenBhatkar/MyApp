package com.deven.MyApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyAppApplication {

	public static void main(String[] args) {
		ApplicationContext  context= SpringApplication.run(MyAppApplication.class);
		Dev obj =context.getBean(Dev.class)	;
		obj.build();

	}

}
