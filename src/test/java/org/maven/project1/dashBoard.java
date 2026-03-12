package org.maven.project1;


import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class dashBoard extends BaseClass{
		 @Test(priority = 1)
		 public void log() throws InterruptedException {
			 browserLaunch("Edge");
			 urlLaunch("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
			 maximise();
			 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			 //Login Page
			 LoginPage l=new LoginPage();
			 l.getUsername().sendKeys("Admin");
			 l.getPassword().sendKeys("Qedge123!@#");
			 l.getClick().click();
			 
			 //PIM Menu click
			 l.getPim().click();
			 
			 //Add Employee cilck
			 l.getAddemp().click();
			 
			 //Input for first name and last Name
			 l.getFirstname().sendKeys("Swetha");
			 l.getLastname().sendKeys("N"); 
			 Thread.sleep(3000);
			 
			 //click Save button
		     l.getSave().click();
		     Thread.sleep(3000);
		     
		     //click Edit an d save button
		     l.getEdit().click();
		     Thread.sleep(3000);
		     l.getSaves().click();
		     Thread.sleep(3000);
		     
		     //Check the employee name 
		     l.getEmplist().click();
		     Thread.sleep(3000);
		     l.getEmpNam().sendKeys("Swetha N");
		     l.getSubmit().click();
		     Thread.sleep(3000);
		     l.getReset().click();
		     Thread.sleep(3000);
		     
		     //Check wrong employee name
		     l.getEmpNam().sendKeys("Swww");
		     l.getSubmit().click();
		     Thread.sleep(5000);
		     l.getReset().click();
		     
		     //Logout button
		     l.getLogout().click();
		     driver.findElement(By.xpath("//a[text()='Logout']")).click();
		     driver.quit();
		 }
		 @Test(priority = 2)
		 public void admin() throws InterruptedException {
			 browserLaunch("Edge");
			 urlLaunch("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
			 maximise();
			 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			 //Login Page
			 LoginPage l=new LoginPage();
			 l.getUsername().sendKeys("Admin");
			 l.getPassword().sendKeys("Qedge123!@#");
			 l.getClick().click();
			 
			 //Click Admin Menu 
			 driver.findElement(By.xpath("//b[text()='Admin']")).click();
			 
			 //Click Add
			 driver.findElement(By.xpath("//input[@name='btnAdd']")).click();
			 Thread.sleep(3000);
			 
			 //Select User roll 
			 driver.findElement(By.id("systemUser_userType")).click();
			 WebElement userroll=driver.findElement(By.id("systemUser_userType"));
			 Select s=new Select(userroll);
			 s.selectByVisibleText("Admin");
			 
			 //Input for Employee name and UserName
			 driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Swetha N");
			 driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("Swethaswe");
			 
			 //Select Status
			 driver.findElement(By.id("systemUser_status")).click();
			 WebElement status=driver.findElement(By.id("systemUser_status"));
			 Select se=new Select(status);
			 se.selectByVisibleText("Enabled");
			 
			 //Click Save Button
			 driver.findElement(By.xpath("//input[@value='Save']")).click();
			 Thread.sleep(3000);
			 
			 //Checking the Employee details
			 driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Swethaswe");
			 driver.findElement(By.xpath("//input[@value='Search']")).click();
			 Thread.sleep(5000);
			 driver.findElement(By.xpath("//input[@value='Reset']")).click();
			 Thread.sleep(5000);
			 
			 //Delect the employee details
			 driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Swethaswe");
			 driver.findElement(By.xpath("//input[@value='Search']")).click();
			 driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
			 driver.findElement(By.xpath("//input[@value='Delete']")).click();
			 driver.findElement(By.xpath("(//input[@value='Ok'])[2]")).click();
			 Thread.sleep(5000);
			 
			 //Logout button
			 l.getLogout().click();
		     driver.findElement(By.xpath("//a[text()='Logout']")).click();
		     driver.quit();
		 }
}
