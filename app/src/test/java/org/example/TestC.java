package org.example;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestC extends BaseTest {
    int r = 0;

    @Test(groups = { "Smoke Test", "Regression" })
    public void TestCase1() {
        driver.get("https://www.facebook.com");
        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

    @Test(groups = { "Smoke Test", "Regression" })
    public void TestCase2() {

        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

    @Test(groups = { "Smoke Test" })
    public void TestCase3() {

        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

    @Test(groups = { "Smoke Test", "Sanity Test" })
    public void TestCase4() {
        Methodname = Thread.currentThread().getStackTrace()[1].getMethodName();
        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

}
