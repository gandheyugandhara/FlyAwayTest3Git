package stepdefinationsfa;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class ViewBookingStep {
	WebDriver driver;
	@Given("the user is logged in")
	public void the_user_is_logged_in() {
		driver = new ChromeDriver();
        driver.get("http://localhost:8080/FlyAway/login");
		 driver.manage().window().maximize(); 
		 driver.findElement(By.name("email_id")).sendKeys("yogeshwargandhe@gmail.com"); 
	     driver.findElement(By.name("pwd")).sendKeys("Yogeshwar@1");
	     driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
	}

	@When("the user navigates to the My Bookings page")
	public void the_user_navigates_to_the_my_bookings_page() {
		driver.findElement(By.xpath("//a[text()='Your Bookings']")).click();
	}

	@Then("all past and upcoming bookings should be displayed")
	public void all_past_and_upcoming_bookings_should_be_displayed() {
		List<WebElement> rows = driver.findElements(By.xpath("//table//tr[position()>1]"));
		System.out.println("Total bookings: " + rows.size());

		// Print each booking row data
		for (WebElement row : rows) {
		    List<WebElement> cols = row.findElements(By.tagName("td"));
		    System.out.println(
		        "Date Of Booking: " + cols.get(0).getText() +
		        " | Source: " + cols.get(1).getText() +
		        " | Destination: " + cols.get(2).getText() +
		        " | Airline: " + cols.get(3).getText() +
		        " | Cost: " + cols.get(4).getText()
		    );
		}
    
	}

}
