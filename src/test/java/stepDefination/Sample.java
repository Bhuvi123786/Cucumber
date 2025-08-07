package stepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.*;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample {
	WebDriver driver;

	@Given("Open Edge Browser")
	public void open_EdgeBrowser() {
		
		//WebDriverManager.edgedriver().setup();
		System.setProperty("Webdriver.egde.driver", "C:\\Users\\jajul\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		driver = new EdgeDriver();
		
	}

	@Given("Open URL")
	
	public void openurl() {
		
		driver.get("https://demo.guru99.com/V4");
	}
	@When("Login Id Login Password")
	public void login_id_login_password() {
		driver.findElement(By.name("uid")).sendKeys("mngr629818");
		driver.findElement(By.name("password")).sendKeys("YpYveqe");
	}

	@When("Click On Submit")
	public void click_on_submit() {
		driver.findElement(By.name("btnLogin")).click();
	}

	  @Then("Redirect to Bankpage") 
	  public void redirect_to_bankpage() {
		  WebElement Image = driver.findElement(By.xpath("/html/body/table/tbody/tr/td/center/img[1]"));
	  if (Image.isDisplayed()) { System.out.println("Login Success"); } 
	  else {
	  System.out.println("Login Failed");
	  }
	  }
}