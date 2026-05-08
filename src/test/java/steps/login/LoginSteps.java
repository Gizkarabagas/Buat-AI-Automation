package steps.login;

import com.microsoft.playwright.Page;
import config.playwright.context.ActiveContext;
import data.automation.Data;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageobject.common.LoadingPO;
import pageobject.login.LoginPO;
import utilities.PlaywrightHelpers;

public class LoginSteps {
    Page page = ActiveContext.getActivePage();
    PlaywrightHelpers playwright = new PlaywrightHelpers(page);
    LoginPO login = new LoginPO(page);
    LoadingPO loadingPO = new LoadingPO(page);

    @Given("user visit buatAi")
    public void user_visit_BuatAi() {
        playwright.navigateTo(Data.URL);
    }

    @When("user login with credential")
    public void user_login_with_credential(DataTable dataTable) {
        var credential  = dataTable.asMaps(String.class, String.class);
        var username = credential.get(0).get("username");
        var password = credential.get(0).get("password");
        login.fillusername(username);
        login.fillpassword(password);
        login.clickbuttonlogin();
    }

    @Then("user will redirect to homepage and see text {string}")
    public void user_will_redirect_to_homepage_and_see_text(String text) {
        String actualText = login.credential(text); // Should return the visible text from the homepage
        Assert.assertEquals(actualText, text, "Expected text not found on homepage");
    }

    @Then("user should redirect to link {string}")
    public void userShouldRedirectToLink(String url) {
        login = new LoginPO(ActiveContext.getActivePage());
        Assert.assertEquals(login.getURL(), url, "Link is not equal");
    }

    @Then("user verify {string}")
    public void userVerify(String verify) {
        Assert.assertEquals(verify, login.verifyerrormessage(verify), verify +" is not exist");
    }

    @And("user logout")
    public void userLogout() {
        login.clickButtonLogout();
    }

    @When("user login with credential and delete email")
    public void userLoginWithCredentialAndDeleteEmail(DataTable dataTable) {
        var credential  = dataTable.asMaps(String.class, String.class);
        var username = credential.get(0).get("username");
        var password = credential.get(0).get("password");
        login.fillusername(username);
        login.clearuserName(username);
        login.fillpassword(password);
        login.clickbuttonlogin();
    }

    @When("user login with credential and delete Password")
    public void userLoginWithCredentialAndDeletePassword(DataTable dataTable) {
        var credential  = dataTable.asMaps(String.class, String.class);
        var username = credential.get(0).get("username");
        var password = credential.get(0).get("password");
        login.fillusername(username);
        login.fillpassword(password);
        login.clearpassword(password);
        login.clickbuttonlogin();
    }

    @When("user click daftar")
    public void userClickDaftar() {
        login.daftar();
    }

    @Then("user redirect to {string}")
    public void userRedirectTo(String Link) {
        loadingPO.waitForLoadingIconDisappear();
        Assert.assertTrue(playwright.getActivePageURL().contains(Link), "Url doesn't match");
    }

    @When("user click lupa kata sandi")
    public void userClickLupaKataSandi() {
        login.lupaKatasandi();
    }

    @When("user login with credential and delete Password and email")
    public void userLoginWithCredentialAndDeletePasswordAndEmail(DataTable dataTable) {
        var credential  = dataTable.asMaps(String.class, String.class);
        var username = credential.get(0).get("username");
        var password = credential.get(0).get("password");
        login.fillusername(username);
        login.clearuserName(username);
        login.fillpassword(password);
        login.clearpassword(password);
        login.clickbuttonlogin();
    }
}
