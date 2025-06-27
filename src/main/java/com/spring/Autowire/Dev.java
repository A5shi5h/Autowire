package com.spring.Autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

     @Autowired //field injection
     @Qualifier("laptop")
     private Computer comp;

//    public Dev(Laptop laptop){  //constructor injection
//       this.laptop = laptop;
//    }

//    @Autowired
//     public void setLaptop(Laptop laptop){ //setter injection but for this we have to use autowiring
//         this.laptop = laptop;
//     }



    public void build(){

        comp.compile();
        System.out.println("Working on the project");
    }
}
