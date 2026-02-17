package frameworks.steps;

import frameworks.config.Config;
import frameworks.pages.LoginPage;

public class OpenLoginPageStep extends AbstractStep {

    private LoginPage loginPage;

    public OpenLoginPageStep(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    @Override
    public void execute() {
        loginPage.open(Config.getInstance().getBaseUrl());
        executeNext();
    }
}
