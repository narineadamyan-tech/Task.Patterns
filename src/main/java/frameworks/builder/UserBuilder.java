package frameworks.builder;

import frameworks.dto.UserDTO;

public class UserBuilder {

    private String username = "defaultUser";
    private String password = "defaultPass";

    public UserBuilder withUsername(String username) {
        this.username = username;
        return this;
    }

    public UserBuilder withPassword(String password) {
        this.password = password;
        return this;
    }

    public UserDTO build() {
        return new UserDTO(username, password);
    }
}
