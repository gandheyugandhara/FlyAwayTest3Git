package stepdefinationsfa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignUpSteps {
	WebDriver driver;
	@Given("the user is on the SignUp page")
	public void the_user_is_on_the_sign_up_page() {
		driver = new ChromeDriver();
        driver.get("http://localhost:8080/FlyAway/signup");
		 driver.manage().window().maximize();

	    
	}

	@When("the user enters valid registration details")
	public void the_user_enters_valid_registration_details() {
		 driver.findElement(By.name("email_id")).sendKeys("testuser@example.com");
         driver.findElement(By.name("pwd")).sendKeys("Test@123");
         driver.findElement(By.name("pwd2")).sendKeys("Test@123");
         driver.findElement(By.name("name")).sendKeys("TestYuga1");
         driver.findElement(By.name("address")).sendKeys("Pune");
         driver.findElement(By.name("city")).sendKeys("Pune");

	    
	}

	@When("clicks the SignUp button")
	public void clicks_the_sign_up_button() {
		 driver.findElement(By.xpath("//button[text()='Signup']")).click();
	}

	@Then("the user should be registered successfully and registration message should be visible")
	public void the_user_should_be_registered_successfully_and_registration_message_should_be_visible() {
		String successMessage = driver.findElement(By.xpath("//a[@href='login']")).getText();
		System.out.println("Link text: " + successMessage);
		assert successMessage.contains("Login to continue checking");
        driver.quit();
	}


}
