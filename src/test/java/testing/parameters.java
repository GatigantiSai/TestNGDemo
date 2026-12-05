package testing;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameters {

    @Test
    @Parameters({"Username","password"})
    public void test(String Username, String password) {

        System.out.println("Username = " + Username);
        System.out.println("Password = " + password);

    }
}