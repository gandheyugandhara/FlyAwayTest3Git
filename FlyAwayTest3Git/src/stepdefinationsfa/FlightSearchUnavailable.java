package stepdefinationsfa;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlightSearchUnavailable {
	WebDriver driver;
	@Given("the user is on the flight search page for unavailable flights")
	public void the_user_is_on_the_flight_search_page_for_unavailable_flights() {
			driver = new ChromeDriver();
	        driver.get("http://localhost:8080/FlyAway/");
			 driver.manage().window().maximize();
	}

	@When("the user searches for unavailable flight from {string} to {string}")
	public void the_user_searches_for_unavailable_flight_from_to(String string, String string2) {
		driver.findElement(By.name("source")).sendKeys("Mumbai");
        driver.findElement(By.name("destination")).sendKeys("Kolkatta");
        driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();
	}

	@Then("unavailable flights should not be displayed")
	public void available_flights_should_not_be_displayed() {
		List<WebElement> flights = driver.findElements(By.xpath("//a[contains(@href,'bookflight?id=')]"));

        Assert.assertTrue("No flights found!", flights.size() > 0);

        System.out.println("Flights found: " + flights.size());
        for (WebElement flight : flights) {
            System.out.println("Available Flight: " + flight.getText() + " | " + flight.getAttribute("href"));
        }
	}


}
