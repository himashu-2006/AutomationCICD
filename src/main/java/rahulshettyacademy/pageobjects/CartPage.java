package rahulshettyacademy.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
    WebDriver driver;

    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;

    @FindBy(css = ".cartSection h3")
    private List<WebElement> productTitles;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public Boolean verifyOrderDisplay(String productName) {
        Boolean match = productTitles.stream()
            .anyMatch(product -> product.getText().equalsIgnoreCase(productName));
        return match;
    }
    public Boolean verifyProductDisplay(String productName) {
    	Boolean match = productTitles.stream()
    		.anyMatch(product -> product.getText().equalsIgnoreCase(productName));
    	return match;
    }
    
    public CheckoutPage gotoCheckout() {
//    	checkoutEle.click();
//    	return new CheckoutPage(driver);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    try {
        // wait until clickable
        wait.until(ExpectedConditions.elementToBeClickable(checkoutEle));
        // scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutEle);
        // try normal click
        checkoutEle.click();
    } catch (Exception e) {
        // fallback: force JS click if intercepted
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutEle);
    }
    return new CheckoutPage(driver);
  }
    
}

