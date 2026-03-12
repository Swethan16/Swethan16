package org.maven.project1;

import java.io.File;
import java.io.IOException;
import java.util.Set;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
public class BaseClass {
	static WebDriver driver;
	static Actions a;
	public static void browserLaunch(String browser) {
		if(browser.equals("Chrome")) {
		  WebDriverManager.chromedriver().setup();
		  driver=new ChromeDriver();
		}
		else if(browser.equals("Edge")){
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else {
			System.err.println("Invaild Browser");
		}
	}
	public static void urlLaunch(String a) {
		driver.get(a);
	}
	public static void maximise() {
		driver.manage().window().maximize();
	}
	public static void userName() {
	    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	}
	public static void passWord() {
	    driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	}
	public static void click() {
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	public static void mouseClick(WebElement w) {
	    a=new Actions (driver);
	    a.click(w).perform();
	}
	public static void goToWindow(int i) {
	    String firstWindow=driver.getWindowHandle();
	    Set<String> s=driver.getWindowHandles();
	    for (String z:s) {
	    if(z!=firstWindow) {
	    driver.switchTo().window(z);
	    }
	 }
  }
    public static File screenshot(String name) throws IOException { 
	    TakesScreenshot t=(TakesScreenshot)driver;
        File src=t.getScreenshotAs (OutputType.FILE);
        File dest=new File("C:\\Users\\SWETHA N\\eclipse-workspace\\MavenPro\\src\\test\\resources\\Screenshot"+name+".png");
        FileUtils.copyFile(src, dest);
        return dest;
     }
}
