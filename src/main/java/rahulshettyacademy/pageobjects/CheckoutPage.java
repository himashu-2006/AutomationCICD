package rahulshettyacademy.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(css = ".action__submit")
	 WebElement submit;
	
	@FindBy(css = "[placeHolder='Select Country']")
	 WebElement country;
	
	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	 WebElement selectCountry;

	 By results = By.cssSelector(".ta-results");

public void selectCountry(String countryName) {
	
	Actions a = new Actions(driver);
	a.sendKeys(country,countryName).build().perform();
	waitForElementToAppear(By.cssSelector(".ta-results"));
	selectCountry.click();
	
}

public ConfermationPage submitOrder() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    try {
        // wait until clickable
        wait.until(ExpectedConditions.elementToBeClickable(submit));
        // scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        // normal click
        submit.click();
    } catch (Exception e) {
        // fallback: force JS click
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
    }
	return new ConfermationPage(driver);
}

}
