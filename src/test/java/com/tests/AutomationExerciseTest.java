package com.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AutomationExerciseTest {

    WebDriver driver;

    // ---------- SETUP ----------
    @BeforeClass
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/");
    }

    // ---------- LOGIN ----------
    @Test(priority = 1)
    public void loginTest() {

    	WebElement Login = driver.findElement(By.xpath("//a[contains(text(),'Login')]"));
        	  Login.click();

        WebElement loginmail = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
              loginmail.sendKeys("jeevangollapalli2003@gmail.com");

        WebElement loginpwd = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
              loginpwd.sendKeys("Dharmitha@2003");

        WebElement loginbtn = driver.findElement(By.xpath("//button[@data-qa='login-button']"));
              loginbtn.click();

        WebElement loggedIn = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));

        Assert.assertTrue(loggedIn.isDisplayed(), "Login failed");
    }

    // ---------- PRODUCT SEARCH ----------
    @Test(priority = 2, dependsOnMethods = "loginTest")
    public void searchProductTest() {

    	WebElement products = driver.findElement(By.xpath("//a[text()=' Products']"));
    	products.click();
    	
    	WebElement searchProduct = driver.findElement(By.xpath("//input[@name='search']"));
    	   searchProduct.sendKeys("Tshirt");
    	   
    	WebElement searchbtn = driver.findElement(By.xpath("//button[i[contains(@class,'fa-search')]]"));
    	   searchbtn.click();


        WebElement searchedProducts = driver.findElement(By.xpath("//h2[text()='Searched Products']"));

        Assert.assertTrue(searchedProducts.isDisplayed(), "Search failed");
    }

    // ---------- ADD TO CART ----------
    @Test(priority = 3, dependsOnMethods = "searchProductTest")
    public void addToCartTest() {
    	
    	WebElement tshirt = driver.findElement(By.xpath("//div[@class='single-products']//p[text()='Men Tshirt']"
    			+ "/ancestor::div[contains(@class,'productinfo')]//a[contains(@class,'add-to-cart')]"));
    	tshirt.click();
    	
    	Actions actions = new Actions(driver);

    	// Hover on product card
    	WebElement productCard = driver.findElement(
    	    By.xpath("//p[text()='Men Tshirt']/ancestor::div[contains(@class,'single-products')]")
    	);
    	actions.moveToElement(productCard).perform();

    	// Click Add to Cart (overlay only)
    	WebElement addtoCart = driver.findElement(By.xpath("//p[text()='Men Tshirt']"
    			+ "/ancestor::div[contains(@class,'single-products')]//div[contains(@class,'product-overlay')]"
    			+ "//a[contains(@class,'add-to-cart')]"));
    	addtoCart.click();


        driver.findElement(By.xpath("//button[text()='Continue Shopping']")).click();
        WebElement cartIcon = driver.findElement(By.xpath("//a[@href='/view_cart']"));
            cartIcon.click();


        WebElement cartItem =  driver.findElement(By.xpath("//td[@class='cart_description']"));

        Assert.assertTrue(cartItem.isDisplayed(), "Product not added to cart");
    }

    // ---------- LOGOUT ----------
    @Test(priority = 4, dependsOnMethods = "addToCartTest")
    public void logoutTest() {

    	WebElement logout = driver.findElement(By.cssSelector("a[href='/logout']"));
    	logout.click();;

        Assert.assertTrue(
                driver.getTitle().contains("Login"),
                "Logout failed");
    }

    // ---------- TEARDOWN ----------
    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}
