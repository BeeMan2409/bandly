package org.example.dto;

import org.example.entity.User;

import java.util.UUID;

public class UserDto {

    public static class UserCreateRequest{

        private String name;
        private String tg;

        public UserCreateRequest(){}

        public String getName() {
            return name;
        }

        public String getTg() {
            return tg;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setTg(String tg) {
            this.tg = tg;
        }
    }

    public static class Login{
        private String name;
        private String password;

        public Login(){}

        public String getName() {
            return name;
        }

        public String getPassword() {
            return password;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    public static class LoginSuccessful{
        private UUID id;
        private String name;

        public LoginSuccessful(){}

        public LoginSuccessful(UUID id, String name) {
            this.id = id;
            this.name = name;
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public static LoginSuccessful from(User user) {
            return new LoginSuccessful(
                    user.getId(),
                    user.getName()
            );
        }
    }

    public static class Registration{
        private String password;
        private String name;

        public Registration(){}

        public Registration(String password, String name) {
            this.password = password;
            this.name = name;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

    }

    public static class RegistrationSuccessful{
        private UUID id;

        public RegistrationSuccessful(){}

        public RegistrationSuccessful(UUID id){
            this.id = id;
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public static RegistrationSuccessful from(User user){
            return new RegistrationSuccessful(user.getId());
        }
    }
}
