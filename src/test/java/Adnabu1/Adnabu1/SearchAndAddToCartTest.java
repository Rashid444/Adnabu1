package Adnabu1.Adnabu1;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class SearchAndAddToCartTest {

		
		WebDriver driver;
		
		WebDriverWait wait;

	    public void launchBrowser() {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        driver.get("https://adnabu-store-assignment1.myshopify.com/");
	    }
	    
	    public void enterStorePassword() {

	        WebElement passwordField = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
	        );

	        passwordField.sendKeys("AdNabuQA");

	        WebElement enterButton = wait.until(
	                ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))
	        );

	        enterButton.click();
	    }

	    public void searchProduct(String productName) {

	        WebElement searchIcon = wait.until(
	                ExpectedConditions.elementToBeClickable(By.xpath("//summary[@aria-label='Search']"))
	        );

	        searchIcon.click();

	        WebElement searchField = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='search']"))
	        );

	        searchField.sendKeys(productName);
	        searchField.submit();
	    }

	    public void openProduct() {

	        WebElement product = wait.until(
	                ExpectedConditions.elementToBeClickable(By.xpath("//a[@id=\"CardLink--7801364480090\"]"))
	        );

	        product.click();
	    }

	    public void addToCart() {

	        WebElement addToCartButton = wait.until(
	                ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='ProductSubmitButton-template--19850788667482__main']"))
	        );

	        addToCartButton.click();
	    }
	    
	    public void verifyCart() {

	        WebElement cartPopup = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Your cart']"))
	        );

	        if(cartPopup.isDisplayed()) {
	            System.out.println("Product successfully added to cart");
	        }
	    }
	    
	    public void closeBrowser() {
	        driver.quit();
	    }
	}


