package framworks.test;

import frameworks.builder.UserBuilder;
import frameworks.driver.DriverManager;
import frameworks.dto.UserDTO;
import frameworks.steps.LoginStep;
import frameworks.steps.OpenLoginPageStep;
import frameworks.steps.Step;
import frameworks.steps.VerifyLoginStep;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import frameworks.pages.LoginPage;

public class LoginTest {

    @Test
    public void loginTest() {

        LoginPage loginPage = new LoginPage();

        UserDTO user = new UserBuilder()
                .withUsername("practice")
                .withPassword("SuperSecretPassword!")
                .build();

        Step open = new OpenLoginPageStep(loginPage);
        Step login = new LoginStep(loginPage, user);
        Step verify = new VerifyLoginStep(loginPage);

        open.setNext(login);
        login.setNext(verify);

        open.execute();
    }

    @AfterEach
    public void tearDown() {
        DriverManager.quit();
    }
}
