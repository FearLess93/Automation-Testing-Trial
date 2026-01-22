package Automation.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Automation.base.BaseTest;
import Automation.pages.LoginPage;

@Listeners(listeners.TestListener.class)
public class EshopLoginTest extends BaseTest {

    LoginPage loginPage;

    String username = "jaxons.danniels";
    String domain = "company.com";
    String password = "User1234";

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @Test
    public void BlankLogin() {
        loginPage.login("", "");
        Assert.assertTrue(loginPage.hasErrors());
    }

    @Test
    public void EmailWithoutAtMarkLogin() {
        loginPage.login(username + domain, password);
        Assert.assertTrue(loginPage.hasErrors());
    }

    @Test
    public void EmailWithoutDomainLogin() {
        loginPage.login(username + "@", password);
        Assert.assertTrue(loginPage.hasErrors());
    }

    @Test
    public void EmailWithoutUsernameLogin() {
        loginPage.login("@" + domain, password);
        Assert.assertTrue(loginPage.hasErrors());
    }

    @Test
    public void EmailWithoutDomainDotLogin() {
        loginPage.login(username + "@companycom", password);
        Assert.assertTrue(loginPage.hasErrors());
    }

    @Test
    public void UppercaseEmailLogin() {
        loginPage.login(username.toUpperCase() + "@" + domain, password);
        Assert.assertFalse(loginPage.hasErrors());
    }

    @Test
    public void ValidLogin() {
        loginPage.login(username + "@" + domain, password);
        Assert.assertFalse(loginPage.hasErrors());
    }

    @Test
    public void LeadingSpaceEmailLogin() {
        loginPage.login(" " + username + "@" + domain, password);
        Assert.assertFalse(loginPage.hasErrors());
    }

    @Test
    public void TrailingSpaceEmailLogin() {
        loginPage.login(username + "@" + domain + " ", password);
        Assert.assertFalse(loginPage.hasErrors());
    }
    }