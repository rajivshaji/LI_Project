package org.example;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestC1 extends BaseTest {
    int r = 0;

    @Test(groups = { "Smoke Test", "Sanity Test" })
    public void TestCase5() {
        driver.get("https://www.google.com");
        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

    @Test(groups = { "Sanity Test", "Full App Test" })
    public void TestCase6() {

        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

    @Test(groups = { "Sanity Test" }, skipFailedInvocations = true)
    public void TestCase7() {

        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }

    @Test(groups = { "Full App Test", "Sanity Test" })
    public void TestCase8() {
        Methodname = Thread.currentThread().getStackTrace()[1].getMethodName();
        r = new Random().nextInt(99 - 1) + 1;
        System.out.println(Methodname + ":" + r);
        Assert.assertTrue(r % 2 == 0, Methodname + " Not Passed");
    }
}
