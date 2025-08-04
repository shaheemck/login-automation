// Enhanced LoginPage.java with missing methods

package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private By userIdInput = By.name("email");
    private By passwordInput = By.name("password");
    private By loginButton = By.xpath("//button[contains(text(), 'Login') or contains(text(), 'Sign In') or contains(text(), 'LOG IN')]");
    private By loginButtonAlt = By.xpath("//input[@type='submit']");
    private By loginButtonAlt2 = By.cssSelector("button[type='submit']");
    private By eyeIcon = By.cssSelector("svg[data-testid='VisibilityIcon']");
    private By eyeIconAlt = By.xpath("//button[contains(@class, 'eye') or contains(@aria-label, 'show') or contains(@aria-label, 'hide')]");
    private By eyeIconAlt2 = By.cssSelector(".password-toggle, .show-password, .hide-password");
    
    // Error message locators
    private By errorMessage = By.cssSelector(".error-message, .alert-danger, .text-danger, [role='alert']");
    private By usernameError = By.xpath("//div[contains(@class, 'error') and contains(text(), 'email') or contains(text(), 'username')]");
    private By passwordError = By.xpath("//div[contains(@class, 'error') and contains(text(), 'password')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Existing methods...
    public void enterUserId(String userId) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(userIdInput));
            element.clear();
            element.sendKeys(userId);
        } catch (Exception e) {
            System.out.println("Could not find email input with name='email'. Trying alternative locators...");
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
                element.clear();
                element.sendKeys(userId);
            } catch (Exception e2) {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']")));
                element.clear();
                element.sendKeys(userId);
            }
        }
    }

    public void enterPassword(String pwd) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
            element.clear();
            element.sendKeys(pwd);
        } catch (Exception e) {
            System.out.println("Could not find password input with name='password'. Trying alternative locators...");
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
                element.clear();
                element.sendKeys(pwd);
            } catch (Exception e2) {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
                element.clear();
                element.sendKeys(pwd);
            }
        }
    }

    public void clickLogin() {
        WebElement loginBtn = null;
        try {
            loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        } catch (Exception e) {
            try {
                loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButtonAlt));
            } catch (Exception e2) {
                loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButtonAlt2));
            }
        }
        loginBtn.click();
    }

    public boolean isLoginButtonEnabled() {
        WebElement loginBtn = null;
        try {
            loginBtn = wait.until(ExpectedConditions.presenceOfElementLocated(loginButton));
        } catch (Exception e) {
            try {
                loginBtn = wait.until(ExpectedConditions.presenceOfElementLocated(loginButtonAlt));
            } catch (Exception e2) {
                loginBtn = wait.until(ExpectedConditions.presenceOfElementLocated(loginButtonAlt2));
            }
        }
        return loginBtn != null && loginBtn.isEnabled();
    }

    // NEW METHODS - Assignment Requirements

    public void clearUserIdField() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(userIdInput));
            element.clear();
        } catch (Exception e) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
                element.clear();
            } catch (Exception e2) {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']")));
                element.clear();
            }
        }
    }

    public void clearPasswordField() {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
            element.clear();
        } catch (Exception e) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
                element.clear();
            } catch (Exception e2) {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
                element.clear();
            }
        }
    }

    public void clickPasswordToggle() {
        WebElement eyeElement = null;
        try {
            eyeElement = wait.until(ExpectedConditions.elementToBeClickable(eyeIcon));
        } catch (Exception e) {
            try {
                eyeElement = wait.until(ExpectedConditions.elementToBeClickable(eyeIconAlt));
            } catch (Exception e2) {
                eyeElement = wait.until(ExpectedConditions.elementToBeClickable(eyeIconAlt2));
            }
        }
        if (eyeElement != null) {
            eyeElement.click();
        }
    }

    public String getPasswordFieldType() {
        WebElement passwordField = null;
        try {
            passwordField = wait.until(ExpectedConditions.presenceOfElementLocated(passwordInput));
        } catch (Exception e) {
            try {
                passwordField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
            } catch (Exception e2) {
                passwordField = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='password']")));
            }
        }
        return passwordField != null ? passwordField.getAttribute("type") : "unknown";
    }

    public String getErrorMessage() {
        try {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return error.getText();
        } catch (Exception e) {
            return "No error message found";
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPageLoaded() {
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(userIdInput),
                ExpectedConditions.presenceOfElementLocated(By.id("email")),
                ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='email']"))
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Utility methods for element presence validation
    public boolean isUserIdFieldPresent() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(userIdInput));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPasswordFieldPresent() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(passwordInput));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEyeIconPresent() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(eyeIcon));
            return true;
        } catch (Exception e) {
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(eyeIconAlt));
                return true;
            } catch (Exception e2) {
                return false;
            }
        }
    }
}