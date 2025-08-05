package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Groups {
	
	WebDriver driver;
	
	  @Test(groups= {"smoke"})
	  void OpenApp() {
		    driver = new EdgeDriver();
		    driver.get("https://demo.guru99.com/V4/");
			driver.manage().window().maximize();
		  
	  }
	  
	  @Test(  groups= {"smoke"})
	  void Login() throws InterruptedException {
		  
		    driver.findElement(By.name("uid")).sendKeys("mngr627326");
			Thread.sleep(3000);
			driver.findElement(By.name("password")).sendKeys("AmYzazY");
			driver.findElement(By.name("btnLogin")).click();
			
		  
	  }
	  
	  @Test( groups= {"smoke","regression"}) 
	  void Search(){
		  
		  System.out.println("I am an Automation Tester");
	  }
	  
	  @Test( dependsOnMethods = {"Search"})
	  void CloseApp() {
		  
		  driver.close();
	  }
	  
	}


