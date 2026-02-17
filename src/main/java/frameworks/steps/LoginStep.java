package frameworks.steps;

import frameworks.dto.UserDTO;
import frameworks.pages.LoginPage;

public class LoginStep extends AbstractStep {

    private LoginPage loginPage;
    private UserDTO user;

    public LoginStep(LoginPage loginPage, UserDTO user) {
        this.loginPage = loginPage;
        this.user = user;
    }

    @Override
    public void execute() {
        loginPage.login(user);
        executeNext();
    }
}
