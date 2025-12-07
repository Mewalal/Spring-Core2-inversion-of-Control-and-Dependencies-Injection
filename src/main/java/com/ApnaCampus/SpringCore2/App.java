package com.ApnaCampus.SpringCore2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class App 
{
    public static void main( String[] args )
    {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Employee Employee = (Employee)applicationContext.getBean("emp");
        System.out.print(Employee);
    
    }
}
