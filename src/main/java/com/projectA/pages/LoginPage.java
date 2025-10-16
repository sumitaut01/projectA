package com.projectA.pages;

import com.framework.actions.WebActions;
import org.openqa.selenium.By;

public class LoginPage {
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginBtn = By.id("loginBtn");
    private final By success = By.id("welcome");

    public void enterUsername(String u){ WebActions.type(username,u); }
    public void enterPassword(String p){ WebActions.type(password,p); }
    public void clickLogin(){ WebActions.click(loginBtn); }
    public boolean isLoginSuccessful(){ return WebActions.getText(success).length()>0; }
}
