package testing;

import org.testng.annotations.Test;

//  TestNG execute test methods in alphabetiacal order
//  @Test(Priority = num) controls the order of execution
//  once you provide priority to the test methods, then order of moethod is not considered
//  priorities can be random numbers( no need to have consecutive numbers)
//  If we donot provide any proirity then  default value is zero
//  If the priorities are same then again execute methods in alphabetical order
//  Negative values are in priorities
//  testNG execute test methods only if they are having @Test annotation.

public class Tests1 {
    @Test(priority = 1)
    void openapp()
    {
        System.out.println("Opening the Application......");
    }
    @Test(priority = 2)
    void login()
    {
        System.out.println("Login to the application");
    }
    @Test(priority = 3)
    void logout()
    {
        System.out.println("Logout to the application");
    }
}
