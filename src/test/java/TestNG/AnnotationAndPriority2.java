package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AnnotationAndPriority2 {
	WebDriver driver;
	
	  @Test(priority=1)
	  void OpenApp() {
		    driver = new EdgeDriver();
		    driver.get("https://demo.guru99.com/V4/");
			driver.manage().window().maximize();
		  
	  }
	  
	  @Test( priority=2, dependsOnMethods = {"OpenApp"} , dataProvider = "DP")
	  void Login(String Email, String PWD) throws InterruptedException {
		  
		    driver.findElement(By.name("uid")).sendKeys(Email);
			Thread.sleep(3000);
			driver.findElement(By.name("password")).sendKeys(PWD);
			driver.findElement(By.name("btnLogin")).click();
			
		  
	  }
	  
	  @Test( priority=3,dependsOnMethods = {"Login"}) 
	  void Search(){
		  
		  System.out.println("I am an Automation Tester");
	  }
	  
	  @Test( dependsOnMethods = {"OpenApp"})
	  void CloseApp() {
		  
		  driver.close();
	  }
	  
	  @DataProvider(name="DP")
	  String[][] Login(){
		  String data[][]= {
				  {"gowthami.neelakantam968@gmail.com","gowthu@1208"},{"gowthami968@yahoo.com", "gowthu123"},{"mngr627326" , "AmYzazY"}
		  } ;return data;
				  }
		  
	  }
	  
	


