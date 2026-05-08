package steps.AgentAi;

import com.microsoft.playwright.Page;
import config.playwright.context.ActiveContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageobject.agentai.AgentAiPO;

import java.util.List;

public class agentAi {
    Page page = ActiveContext.getActivePage();
    AgentAiPO agentai = new AgentAiPO(page);

    @And("user click create Agent")
    public void userClickCreateAgent() {
        agentai.addAgent();
    }

    @And("user go to section agent")
    public void userGoToSectionAgent() {
        agentai.agentSection();
    }

    @And("user fill name agent with {string}")
    public void userFillNameAgentWith(String text) {
        agentai.setFillNameAgent(text);
    }

    @And("user search knowledge {string}")
    public void userSearchKnowledge(String text) {
        agentai.setSearchProduct(text);
    }

    @Then("user click simpan dan terbitkan {string}")
    public void userClickSimpanDanTerbitkan(String text) {
        agentai.verifySuccesslatihAi(text);
    }

    @And("user delete agent ai")
    public void userDeleteAgentAi() {
        agentai.deleteAgentAi();
    }

    @Then("user see pop up {string}")
    public void userSeePopUp(String Text) {
        Assert.assertEquals(Text, agentai.verifySuccessDeleteAgent(Text), Text +" is not exist");
    }

    @And("user click ubah agent")
    public void userClickUbahAgent() {
        agentai.ubahAgent();
    }

    @And("user click selanjutnya")
    public void userClickSelanjutnya() {
        agentai.selanjutnyaAgentai();
    }

    @And("user search empty knowledge {string}")
    public void userSearchEmptyKnowledge(String text) {
        agentai.searchEmptyProduct(text);
    }

    @And("user fill welcome message with {string}")
    public void userFillWelcomeMessageWith(String Text) {
        agentai.setWelcomeMessage(Text);
    }

    @Then("user click simpan sebagai draft {string}")
    public void userClickSimpanSebagaiDraft(String text) {
        agentai.verifyDraftAgent(text);
    }

    @And("user click see data product")
    public void userClickSeeDataProduct() {
        agentai.clickOnSeeProduct();
    }

    @And("user fill waktu tunggu atur sendiri {string} detik")
    public void userFillWaktuTungguAturSendiriDetik(String text) {
        // Write code here that turns the phrase above into concrete actions
        agentai.fillWaktuTUngguSendiri(text);
    }

    @And("user fill waktu tunggu {string} detik")
    public void userFillWaktuTungguDetik(String text) {
        agentai.selectWaktuTunggu(text);
    }

    @And("user click contoh balasan AI")
    public void userClickContohBalasanAI() {
        agentai.clickCOntohBalasanAI();
    }

    @And("user click ekespedisi :")
    public void userClickEkespedisi(List<String> tableHeader) {
        agentai.SelectExpedisi(tableHeader);
    }

    @Then("user verify ekspedisi checked :")
    public void userVerifyEkspedisiChecked(List<String> tableHeader) {
        Assert.assertTrue(agentai.isAllExpedisiChecked(tableHeader), "Not all expeditions are checked!");
    }

    @And("user click all ekspedisi")
    public void userClickAllEkspedisi() {
        agentai.SelectAllExpedisi();

    }

    @And("user click favorite ekspedisi :")
    public void userClickFavoriteExpedisi(List<String> tableHeader) {
        agentai.selectFavoriteExpedisi(tableHeader);

    }

    @Then("user verify favorite ekspedisi checked :")
    public void userVerifyFavoriteExpedisiChecked(List<String> tableHeader) {
        Assert.assertTrue(agentai.isAllFavoriteEkspedisiChecked(tableHeader), "Not all favorite expeditions are marked as favorite!");
    }

    @Then("user verify unfavorite ekspedisi unchecked :")
    public void userVerifyUnfavoriteEkspedisiUnchecked(List<String> tableHeader) {
        Assert.assertTrue(agentai.isAllFavoriteEkspedisiUnchecked(tableHeader), "Not all favorite expeditions are marked as unfavorite!");
    }

    @And("user click Unfavorite ekspedisi :")
    public void userClickUnfavoriteEkspedisi(List<String> tableHeader) {
        agentai.selectUnfavoriteExpedisi(tableHeader);
    }
}
