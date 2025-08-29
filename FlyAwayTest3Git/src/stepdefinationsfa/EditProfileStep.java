package stepdefinationsfa;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class EditProfileStep {
	WebDriver driver;
	@Given("the user is logged in for FlyAway")
	public void the_user_is_logged_in_for_fly_away() {
		driver = new ChromeDriver();
        driver.get("http://localhost:8080/FlyAway/login");
		 driver.manage().window().maximize();
		 driver.findElement(By.name("email_id")).sendKeys("yogeshwargandhe@gmail.com"); 
	     driver.findElement(By.name("pwd")).sendKeys("Yogeshwar@1");
	     driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
	
	}

	@When("the user navigates to the Edit Profile page for Flyaway")
	public void the_user_navigates_to_the_edit_profile_page_for_flyaway() {
        driver.findElement(By.xpath("//a[text()='Edit Profile']")).click();

	}

	@When("updates the profile details")
	public void updates_the_profile_details() {
		driver.findElement(By.name("address")).clear();
		driver.findElement(By.name("address")).sendKeys("Pune Updated");

	}

	@When("clicks the Update button")
	public void clicks_the_update_button() {
		driver.findElement(By.name("pwd")).clear();
		driver.findElement(By.name("pwd")).sendKeys("Yogeshwar1");

		driver.findElement(By.name("pwd2")).clear();
		driver.findElement(By.name("pwd2")).sendKeys("Yogeshwar1");
		// Update Address
		driver.findElement(By.name("address")).clear();
		driver.findElement(By.name("address")).sendKeys("Pune Updated");
		driver.findElement(By.xpath("//button[text()='Update']")).click();

	}

	@Then("the profile should be updated successfully")
	public void the_profile_should_be_updated_successfully() {
		WebElement dashboardHeader = driver.findElement(By.xpath("//h3[normalize-space()='FLYAWAY - DASHBOARD']"));
		Assert.assertTrue(dashboardHeader.isDisplayed());

	}



}
