package rahulshettyacademy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class ConfermationPage extends AbstractComponent {
	
	WebDriver driver;

	public ConfermationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css = ".hero-primary")
	WebElement confimationMessage;
	
	public String getConfirmationMessage() {
		
		CheckoutPage cp = new CheckoutPage(driver);
	
		return confimationMessage.getText();
	}

}
