package com.ApnaCampus.SpringCore2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class App3 
{
    public static void main( String[] args )
    {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext3.xml");
        Car Car = (Car)applicationContext.getBean("car");
//           System.out.println(Car);
  
       
       
    }
}
