package com.testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppTest {
    @Test
    public void studentNameTest() throws InterruptedException{ 
        WebDriver driver = new ChromeDriver();

        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("registerBtn")).click();

        Thread.sleep(3000);

        String value = driver.findElement(By.id("message")).getText();

        Assert.assertEquals(value, "Student name is required");

        driver.quit();
    }

    @Test
    public void emailTest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id("registerBtn")).click();

        Thread.sleep(3000);
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Email is required");

        driver.quit();
    }

    @Test
    public void emailTest2() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id("email")).sendKeys("Abc123");
        driver.findElement(By.id("registerBtn")).click();

        Thread.sleep(3000);
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Invalid email format");

        driver.quit();
    }

    @Test
    public void mobilenumbertest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483");
        driver.findElement(By.id("registerBtn")).click();

        Thread.sleep(3000);
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Mobile number should be exactly 10 digits");

        driver.quit();

    }

    @Test 
    public void gendertest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483571");
        driver.findElement(By.id("registerBtn")).click();

        Thread.sleep(3000);
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Gender is required");

        driver.quit();

    }
    
    @Test
    public void departmenttest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483571");
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("female")).click();
        
        driver.findElement(By.id("registerBtn")).click();

        Thread.sleep(3000);
        String str = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(str, "Department is required");

        driver.quit();

    }

    @Test 
    public void passwordtest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483571");
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("female")).click();
        WebElement value1 = driver.findElement(By.id("department"));
        Select option = new Select(value1);
        option.selectByValue("CSE");

        Thread.sleep(3000);
        driver.findElement(By.id("password")).sendKeys("123");
        driver.findElement(By.id("registerBtn")).click();
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Password should be minimum 8 characters");

        driver.quit();
    }

     @Test 
    public void confirmpasswordtest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483571");
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("female")).click();
        WebElement value1 = driver.findElement(By.id("department"));
        Select option = new Select(value1);
        option.selectByValue("CSE");

        Thread.sleep(3000);
        driver.findElement(By.id("password")).sendKeys("abc@123456789");
        driver.findElement(By.id("confirmPassword")).sendKeys("abc@123");
        driver.findElement(By.id("registerBtn")).click();
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Password and confirm password should match");

        driver.quit();
    }

    @Test 
    public void conditionboxtest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483571");
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("female")).click();
        WebElement value1 = driver.findElement(By.id("department"));
        Select option = new Select(value1);
        option.selectByValue("CSE");

        Thread.sleep(3000);
        driver.findElement(By.id("password")).sendKeys("abc@123456789");
        driver.findElement(By.id("confirmPassword")).sendKeys("abc@123456789");
        driver.findElement(By.id("terms"));
        driver.findElement(By.id("registerBtn")).click();
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Please accept terms and conditions");

        driver.quit();
    }

     @Test 
    public void pagetest() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/abina/Downloads/index.html");

        driver.findElement(By.id("studentName")).sendKeys("Abc");
        driver.findElement(By.id( "email")).sendKeys("Abc@gamil.com");
        driver.findElement(By.id("mobile")).sendKeys("9363483571");
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("female")).click();
        WebElement value1 = driver.findElement(By.id("department"));
        Select option = new Select(value1);
        option.selectByValue("CSE");

        Thread.sleep(3000);
        driver.findElement(By.id("password")).sendKeys("abc@123456789");
        driver.findElement(By.id("confirmPassword")).sendKeys("abc@123456789");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("registerBtn")).click();
        String value = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(value, "Registration successful");

        driver.quit();
    }
       
}