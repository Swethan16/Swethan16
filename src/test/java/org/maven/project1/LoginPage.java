package org.maven.project1;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass{
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="txtUsername")
          private WebElement username;
    public WebElement getUsername() {
    	  return username;
    }
    @FindBy(name="txtPassword")
          private WebElement password;
    public WebElement getPassword() {
    	  return password;
    }   
    @FindBy(xpath=("//input[@type='submit']"))
          private WebElement click;
    public WebElement getClick() {
	      return click;
    }
    @FindBy(xpath=("//p[text()='Forgot your password? ']"))
    	  private WebElement forgot;
    public WebElement getForget() {
          return forgot;
    }
    @FindBy(xpath=("//b[text()='PIM']"))
         private WebElement pim;
    public WebElement getPim() {
	     return pim;
}
    @FindBy(xpath=("//a[text()='Add Employee']"))
          private WebElement addemp;
    public WebElement getAddemp() {
    	  return addemp;
    }
    @FindBy(xpath=("//input[@name='firstName']"))
          private WebElement firstName;
    public WebElement getFirstname() {
    	  return firstName;
    }
    @FindBy(name="lastName")
          private WebElement lastName;
    public WebElement getLastname() {
     	  return lastName;
    }
    @FindBy(xpath=("//input[@value='Save']"))
          private WebElement save;
    public WebElement getSave() {
    	  return save;
    }
    @FindBy(xpath=("//input[@value='Edit']"))
         private WebElement edit;
    public WebElement getEdit() {
	     return edit;
    }
    @FindBy(xpath=("//input[@value='Save']"))
         private WebElement saves;
    public WebElement getSaves() {
	     return saves;
    } 
    @FindBy(xpath=("//a[text()='Employee List']"))
         private WebElement empList;
    public WebElement getEmplist() {
         return empList;
    } 
    @FindBy(xpath=("(//input[@type='text'])[1]"))
          private WebElement empNam;
    public WebElement getEmpNam() {
	      return empNam;
    }
    @FindBy(xpath=("//input[@value='Search']"))
          private WebElement submit;
    public WebElement getSubmit() {
          return submit;
    }
    @FindBy(xpath=("//input[@value='Reset']"))
          private WebElement reset;
    public WebElement getReset() {
          return reset;
    }
   
   
    @FindBy(xpath=("//a[@id='welcome']"))
          private WebElement logout;
    public WebElement getLogout() {
          return logout;
    }
    
    
}
