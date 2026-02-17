package frameworks.pages;

import frameworks.dto.UserDTO;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "submit-login")
    private WebElement loginButton;

    @FindBy(id = "flash-message")
    private WebElement welcomeMessage;

    public void open(String url) {
        driver.get(url);
    }

    public void login(UserDTO user) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", usernameField);

        usernameField.sendKeys(user.username());
        passwordField.sendKeys(user.password());
        loginButton.click();
    }

    public String getWelcomeMessage() {
        return welcomeMessage.getText();
    }
}
