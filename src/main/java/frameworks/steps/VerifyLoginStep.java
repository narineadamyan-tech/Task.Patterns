package frameworks.steps;

import frameworks.pages.LoginPage;
import org.junit.jupiter.api.Assertions;

public class VerifyLoginStep extends AbstractStep {

    private LoginPage loginPage;

    public VerifyLoginStep(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    @Override
    public void execute() {
        String message = loginPage.getWelcomeMessage();
        Assertions.assertTrue(message.contains("You logged into a secure area!"));
        executeNext();
    }
}
