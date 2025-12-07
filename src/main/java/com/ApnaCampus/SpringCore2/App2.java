package com.ApnaCampus.SpringCore2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class App2 
{
    public static void main( String[] args )
    {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext2.xml");
        Student Student = (Student)applicationContext.getBean("stu");
        Employee Employee =(Employee)applicationContext.getBean("emp");
        System.out.println(Employee);
        System.out.print(Student +"\n");
        
//        Student Student1 = (Student)applicationContext.getBean("stu");
//        System.out.print(Student1);
    }
}
