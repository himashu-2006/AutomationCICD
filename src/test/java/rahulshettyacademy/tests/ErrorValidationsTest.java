package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;



import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfermationPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
   // new change add
	// public static void main(String[] args) throws InterruptedException {

	// ----------- Setup -----------
	@Test(groups = {"ErrorHandling"},retryAnalyzer=Retry.class)

	public void LoginErrorValidation() throws IOException, InterruptedException {
		String productName = "ZARA COAT 3";

		landingPage.loginApplication("Himquix123@gmail.com", "Himax@321");
		String m = landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		System.out.println(m);
	}
	@Test

	public void ProductErrorValidation() throws IOException, InterruptedException {
		String productName = "ZARA COAT 3";

		ProductCatalogue productCatalogue = landingPage.loginApplication("Himquix123@gmail.com", "Himax@$321");

		// ----------- Product Catalogue -----------
//        
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);

		// ----------- Cart Page -----------
		CartPage cartPage = productCatalogue.gotoCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
//		System.out.println(confirmMessage);
		// ----------- Cleanup -----------
//	
	}
	
}
