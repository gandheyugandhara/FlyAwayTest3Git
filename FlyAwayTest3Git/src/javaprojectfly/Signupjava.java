package javaprojectfly;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Signupjava {
	 public static void main(String[] args) {
		 
		 ChromeDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("http://localhost:8080/FlyAway/signup");
		 driver.findElement(By.name("email_id")).sendKeys("testuser@example.com");
         driver.findElement(By.name("pwd")).sendKeys("Test@123");
         driver.findElement(By.name("pwd2")).sendKeys("Test@123");
         driver.findElement(By.name("name")).sendKeys("TestYuga");
         driver.findElement(By.name("address")).sendKeys("Pune");
         driver.findElement(By.name("city")).sendKeys("Pune");

         // Click the SignUp button
         driver.findElement(By.xpath("//button[text()='Signup']")).click();
		 
	 }
}
