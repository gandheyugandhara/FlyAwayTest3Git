package stepdefinationsfa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSuccessStep {
	WebDriver driver;
	@Given("the user is on the Login page")
	public void the_user_is_on_the_login_page() {
		driver = new ChromeDriver();
        driver.get("http://localhost:8080/FlyAway/login");
		 driver.manage().window().maximize();
	}

	@When("the user enters valid credentials")
	public void the_user_enters_valid_credentials() {
		driver.findElement(By.name("email_id")).sendKeys("testuser@example.com"); 
        driver.findElement(By.name("pwd")).sendKeys("Test@123");
	}

	@When("clicks the Login button")
	public void clicks_the_login_button() {
   
       driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

	}


@Then("the user should be redirected to the dashboard")
	public void the_user_should_be_redirected_to_the_dashboard() {
  String expectedUrl = "http://localhost:8080/FlyAway/dashboard"; 
        if (driver.getCurrentUrl().equals(expectedUrl)) {
            System.out.println("✅ Login Successful!");
        } else {
            System.out.println("❌ Login Failed!");
        }
        driver.quit();
    }
	
}
