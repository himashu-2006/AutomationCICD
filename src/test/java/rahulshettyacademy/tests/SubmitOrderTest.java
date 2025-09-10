package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfermationPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	// public static void main(String[] args) throws InterruptedException {
	String productName = "ZARA COAT 3";

	// ----------- Setup -----------

	@Test(dataProvider = "getData", groups = { "Purchase" })

	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		// ----------- Product Catalogue -----------
//        
		List<WebElement> products = productCatalogue.getProductList();
		//String productName = input.get("product");
		productCatalogue.addProductToCart(input.get("product"));
		//productCatalogue.addProductToCart(productName);

		// ----------- Cart Page -----------
		CartPage cartPage = productCatalogue.gotoCartPage();
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);

		// ----------- Checkout Page -----------
		CheckoutPage checkoutPage = cartPage.gotoCheckout();
		checkoutPage.selectCountry("India");

		// ----------- Confirmation Page -----------
		ConfermationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.contains("THANKYOU FOR THE ORDER."));
		System.out.println(confirmMessage);
		// ----------- Cleanup -----------
//	
	}

	@Test(dependsOnMethods = { "submitOrder" })
	// @Test(dataProvider="getData", dependsOnMethods={"submitOrder"})
	public void OrderHistoryTest() {
		String productName = "ZARA COAT 3";

		ProductCatalogue productCatalogue = landingPage.loginApplication("Himquix123@gmail.com", "Himax@$321");
		OrderPage ordersPage = productCatalogue.gotoOrdersPage();
		Assert.assertTrue(ordersPage.verifyProductDisplay(productName));
	}


	//Extent Reports-

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");

		return new Object[][] { { data.get(0) }, { data.get(1) } };

//	        return new Object[][]  {
//	        	{"Himquix123@gmail.com","Himax@$321","ZARA COAT 3"},{"Himquix123@gmail.com","Himax@$321","ADIDAS ORIGINAL"}
//	        };

//				  HashMap<String,String> map = new HashMap<String,String>();
//				  map.put("email", "Himquix123@gmail.com");
//				  map.put("password", "Himax@$321");
//				  map.put("product", "ZARA COAT 3");
//				  
//				  
//				  HashMap<String,String> map1 = new HashMap<String,String>();
//				  map1.put("email", "kairo321@gmail.com");
//				  map1.put("password", "Himax@$321");
//				  map1.put("product", "ADIDAS ORIGINAL");   
//				  return new Object[][] {
//	            { map },
//	            { map1}
//	        };
	}

	// To Verify ZARA COAT 3is displaying in orders page

}
