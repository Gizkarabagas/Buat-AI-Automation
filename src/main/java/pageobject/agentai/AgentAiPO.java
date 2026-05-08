package pageobject.agentai;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import utilities.PlaywrightHelpers;

import java.util.List;

public class AgentAiPO {
    private Page page;
    PlaywrightHelpers playwright;

    Locator agentAi;
    Locator buatAgent;
    Locator fillNameAgent;
    Locator btnSelanjutnya;
    Locator searchProduct;
    Locator gunakanProduct;
    Locator simpanDanterbitkan;
    Locator tripelDotAgentAi;
    Locator deleteAgentAi;
    Locator SuccessDeleteAgent;
    Locator confirmDeleteAgent;
    Locator ubahAgent;
    Locator btnSimpanSebagaiDraft;
    Locator btnSimpanDanTeribtkanConfirm;
    Locator btnSeeProduct;
    Locator btnAllCheckEkspedisi;

    public AgentAiPO(Page page ){
        this.page = page;
        playwright = new PlaywrightHelpers(page);

        agentAi = page.getByLabel("button-agent-ai-tab");
        buatAgent = page.getByLabel("button-create-agent");
        fillNameAgent = page.getByPlaceholder("Diana AI");
        btnSelanjutnya = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Selanjutnya"));
        searchProduct = page.getByPlaceholder("cari Produk");
        gunakanProduct = page.getByLabel("button-use-knowledge");
        simpanDanterbitkan =  page.getByLabel("button-ai-knowledge-save-and-train-popup");
        tripelDotAgentAi = page.getByLabel("button-agent-action-menu");
        deleteAgentAi = page.getByLabel("button-delete-agent");
        SuccessDeleteAgent = page.getByText("hapus agen AI berhasil");
        confirmDeleteAgent = page.getByLabel("button-delete-wa-number-confirm");
        ubahAgent =  page.getByLabel("button-train-agent");
        btnSimpanSebagaiDraft =page.getByLabel("button-ai-knowledge-save-as-draft");
        btnSimpanDanTeribtkanConfirm = page.getByLabel("button-ai-knowledge-save-and-train-confirm");
        btnSeeProduct = page.getByLabel("button-preview-knowledge");
        btnAllCheckEkspedisi = page.getByLabel("select-all-checkbox");
    }

    /**
     * user click agent section
     */
    public void agentSection(){
        playwright.clickOn(agentAi);
    }

    /**
     * user click add agent
     */
    public void addAgent(){
        playwright.clickOn(buatAgent);
    }

    /**
     * user fill name agent
     * @param nameAgent
     */

    public void setFillNameAgent(String nameAgent){
        playwright.clickOn(fillNameAgent);
        playwright.fill(fillNameAgent,nameAgent);
    }

    /**
     * user search product on agent ai
     * @param product
     */

    public void setSearchProduct(String product){
        playwright.clickOn(searchProduct);
        playwright.fill(searchProduct, product);
        playwright.clickOn(page.getByText(product));
        playwright.clickOn(gunakanProduct);
    }

    /**
     * user search empty product on agent ai
     * @param product
     */

    public void searchEmptyProduct(String product){
        playwright.fill(searchProduct, product);
    }

    /**
     * verify Success latih ai
     */
    public String verifySuccesslatihAi(String text) {
        playwright.clickOn(simpanDanterbitkan);
        playwright.clickOn(btnSimpanDanTeribtkanConfirm);
        return playwright.getText(
                page.locator("text=\"" + text + "\"")
        );
    }

    /**
     * verify draft agent
     * @param text
     * @return
     */
    public String verifyDraftAgent(String text){
        playwright.clickOn(btnSimpanSebagaiDraft);
        return playwright.getText(
                page.locator("text=\"" + text + "\"")
        );
    }

    /**
     * user delete agent ai
     */
    public void deleteAgentAi(){
        playwright.forceClickOn(tripelDotAgentAi);
        playwright.clickOn(deleteAgentAi);
        playwright.clickOn(confirmDeleteAgent);
    }

    /**
     * verify success delete agent
     * @param text
     * @return
     */
    public String verifySuccessDeleteAgent(String text){
        return playwright.getText(
                page.getByText(text, new Page.GetByTextOptions().setExact(true))
        );
    }

    /**
     * user click ubah agent
     */
    public void ubahAgent () {
        playwright.clickOn(ubahAgent);
    }

    /**
     * user click selanjutnya agent ai setting
     */
    public void selanjutnyaAgentai(){
        playwright.clickOn(btnSelanjutnya);
    }

    /**
     * user fill welcome message
     * @param text
     */
    public void setWelcomeMessage(String text){
        Locator welcomeMessage = page.getByPlaceholder("Halo! Ada yang bisa saya bantu? Yuk, tanya-tanya dulu seputar produk kami 😊");
        playwright.fill(welcomeMessage, text);
    }

    /**
     * user click on contoh balasan AI
     * @param
     */
    public void clickCOntohBalasanAI(){
        Locator balasanAI = page.getByLabel("sample-ai-response-button");
        playwright.clickOn(balasanAI);
    }

    /**
     * user click on tombol lihat product
     */
    public void clickOnSeeProduct(){
        playwright.clickOn(btnSeeProduct);
    }

    public void fillWaktuTUngguSendiri(String text){
        Locator waktuTungguSendiri = page.locator("//input[@name='responseDelay']");
        playwright.fill(waktuTungguSendiri, text);
    }

    public void selectWaktuTunggu (String text){
        Locator selectWaktuTunggu = page.locator("//button[@id='responseDelay']");
        playwright.clickOn(selectWaktuTunggu);
        playwright.clickOnText(text);
    }

    /**
     * Select expeditions according to the given list. If all checkboxes are already checked, they will be unchecked first.
     * Then only the expeditions in the list will be checked.
     */
    public void SelectExpedisi(List<String> ekspedisiList) {
        Locator allCheckboxes = page.locator("[aria-label^='select-expedition-checkbox-']");
        int count = allCheckboxes.count();
        int checkedCount = page.locator("[aria-label^='select-expedition-checkbox-'][aria-checked='true']").count();

        // Jika semua checked, klik btnAllCheckEkspedisi untuk UNCHECK semua
        if (checkedCount == count && count > 0) {
            playwright.clickOn(btnAllCheckEkspedisi);
        }

        // Pilih ekspedisi sesuai list
        for (String ekspedisi : ekspedisiList) {
            Locator expedisiCheckbox = page.getByLabel("select-expedition-checkbox-" + ekspedisi);
            expedisiCheckbox.scrollIntoViewIfNeeded();
            if (!"true".equals(expedisiCheckbox.getAttribute("aria-checked"))) {
                playwright.clickOn(expedisiCheckbox);
            }
        }
    }

    /**
     * Verify all expeditions in the list are checked.
     */
    public boolean isAllExpedisiChecked(List<String> ekspedisiList) {
        for (String ekspedisi : ekspedisiList) {
            Locator expedisiCheckbox = page.getByLabel("select-expedition-checkbox-" + ekspedisi);
            String checked = expedisiCheckbox.getAttribute("aria-checked");
            if (!"true".equals(checked)) {
                return false;
            }
        }
        return true;
    }

    /**
     * select all expedisi
     */
    public void SelectAllExpedisi(){
        playwright.clickOn(btnAllCheckEkspedisi);
    }

    /**
     * Select favorite expeditions according to the given list.
     */
    public void selectFavoriteExpedisi(List<String> ekspedisiList) {
        for (String ekspedisi : ekspedisiList) {
            Locator favoriteBtn = page.getByLabel("favorite-expedition-button-" + ekspedisi);
            favoriteBtn.scrollIntoViewIfNeeded();
            // Only click if it's not already marked as favorite
            if (!"true".equals(favoriteBtn.getAttribute("data-checked"))) {
                playwright.clickOn(favoriteBtn);
            }
        }
    }

    /**
     * Verify all favorite expeditions in the list are marked as favorite (checked).
     */
    public boolean isAllFavoriteEkspedisiChecked(List<String> ekspedisiList) {
        for (String ekspedisi : ekspedisiList) {
            Locator favoriteBtn = page.getByLabel("favorite-expedition-button-" + ekspedisi);
            favoriteBtn.waitFor();

            String dataChecked = favoriteBtn.getAttribute("data-checked");

            System.out.println("Ekspedisi: " + ekspedisi + " | data-checked: " + dataChecked); // Debugging

            if (!"true".equals(dataChecked)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Verify all favorite expeditions in the list are marked as unfavorite (unchecked).
     */
    public boolean isAllFavoriteEkspedisiUnchecked(List<String> ekspedisiList) {
        for (String ekspedisi : ekspedisiList) {
            Locator favoriteBtn = page.getByLabel("favorite-expedition-button-" + ekspedisi);
            favoriteBtn.waitFor();

            String dataChecked = favoriteBtn.getAttribute("data-checked");

            System.out.println("Ekspedisi: " + ekspedisi + " | data-checked: " + dataChecked); // Debugging

            if ("true".equals(dataChecked)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Select unfavorite expeditions according to the given list.
     */
    public void selectUnfavoriteExpedisi(List<String> ekspedisiList) {
        for (String ekspedisi : ekspedisiList) {
            Locator favoriteBtn = page.getByLabel("favorite-expedition-button-" + ekspedisi);
            favoriteBtn.scrollIntoViewIfNeeded();
            // Only click if it's already marked as favorite
            if (!"false".equals(favoriteBtn.getAttribute("data-checked"))) {
                playwright.clickOn(favoriteBtn);
            }
        }
    }
}
