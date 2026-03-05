package Adnabu1.Adnabu1;


public class TestCases {
	
	public static void main(String[] args) {
		
		 SearchAndAddToCartTest test = new SearchAndAddToCartTest();

	     test.launchBrowser();
	     test.enterStorePassword();
	     test.searchProduct("Snowboard");
	     test.openProduct();
	     test.addToCart();
	     test.verifyCart();
	     test.closeBrowser(); 

	}
	}


