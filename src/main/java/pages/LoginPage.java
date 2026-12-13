package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;
    private By UsernameField = By.name("username");
    private By PasswordField = By.name("password");
    private By LoginButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver){         //constructor
        this.driver = driver;
    }

    public void enterUsername(String username){
        driver.findElement(UsernameField).sendKeys(username);

    }

    public void enterPassword(String password){
        driver.findElement(PasswordField).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(LoginButton).click();
    }

}
