package org.example;

import org.springframework.stereotype.Component;

@Component
public class Desktop {

    public Desktop(){
        System.out.println("Desktop Constructor creating");
    }

    public void compile()
    {
        System.out.println( "Desktop is compiling!" );
    }
}
