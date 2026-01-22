package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import Automation.base.BaseTest;
import Automation.pages.LoginPage;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("\n❌ TEST FAILED: " + result.getName());

        // Print assertion failure reason
        if (result.getThrowable() != null) {
            System.out.println("REASON: " + result.getThrowable().getMessage());
        }

        // Access driver from BaseTest
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            BaseTest base = (BaseTest) testClass;

            try {
                LoginPage loginPage = new LoginPage(base.driver);
                loginPage.printErrors(result.getName());
            } catch (Exception e) {
                System.out.println("Unable to fetch validation errors");
            }
        }

        System.out.println("--------------------------------------------------");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n✔ Test execution completed");
    }
}
