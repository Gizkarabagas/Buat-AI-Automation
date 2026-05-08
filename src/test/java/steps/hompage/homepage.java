package steps.hompage;

import com.microsoft.playwright.Page;
import config.playwright.context.ActiveContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageobject.agentai.AgentAiPO;
import pageobject.homepage.HomepagePO;

import java.util.List;

public class homepage {
    Page page = ActiveContext.getActivePage();
    HomepagePO hompage = new HomepagePO(page);


    @And("user search agent {string}")
    public void userSearchAgent(String text) {
        hompage.searchAgent(text);
    }


}
