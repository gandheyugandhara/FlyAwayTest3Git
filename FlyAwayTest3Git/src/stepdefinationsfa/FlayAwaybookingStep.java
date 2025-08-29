package stepdefinationsfa;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlayAwaybookingStep {
	WebDriver driver;
	@Given("the user is logged into FlyAway")
	public void the_user_is_logged_into_fly_away() {
		driver = new ChromeDriver();
        driver.get("http://localhost:8080/FlyAway/login");
		 driver.manage().window().maximize(); 
		 driver.findElement(By.name("email_id")).sendKeys("yogeshwargandhe@gmail.com"); 
	     driver.findElement(By.name("pwd")).sendKeys("Yogeshwar@1");
	     driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
	     driver.findElement(By.xpath("//a[text()='Home']")).click();
	}

	@Given("searches for a flight from {string} to {string} and click on submit")
	public void searches_for_a_flight_from_to_and_click_on_submit(String string, String string2) {
		 driver.findElement(By.name("source")).sendKeys("Bangalore");
	     driver.findElement(By.name("destination")).sendKeys("Chennai");
	     driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();
	   
	}

	@When("the user selects a flight in FlyAway and clicked on booked flight with payment")
	public void the_user_selects_a_flight_in_fly_away_and_clicked_on_booked_flight() {
	driver.findElement(By.xpath("//a[contains(@href,'bookflight?id=')]")).click();
	driver.findElement(By.xpath("//a[text()='Click to complete booking']")).click();
	}
	
	@Then("the FlyAway booking confirmation should be displayed")
	public void the_fly_away_booking_confirmation_should_be_displayed() {
		WebElement confirmation = driver.findElement(By.xpath("//h3[contains(text(),'BOOKING CONFIRMATION')]"));
		Assert.assertTrue(confirmation.isDisplayed());
       // Assert.assertEquals("Booking Confirmed!", confirmation.getText());
	}

}
