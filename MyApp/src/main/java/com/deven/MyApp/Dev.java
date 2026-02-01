package com.deven.MyApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    private Laptop laptop ;

    @Autowired
    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void build(){
        System.out.println("Hi i am a Dev ");
        System.out.println("And i need a laptop\n");
        laptop.compile();
    }


}
