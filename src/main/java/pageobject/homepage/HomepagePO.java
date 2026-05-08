package pageobject.homepage;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import utilities.PlaywrightHelpers;

public class HomepagePO {
    private Page page;
    PlaywrightHelpers playwright;


    Locator searchAgent;

    public HomepagePO(Page page) {
        this.page = page;
        this.playwright = new PlaywrightHelpers(page);

        searchAgent = page.getByPlaceholder("Cari agen AI berdasarkan nama...");
    }

    public void searchAgent(String text){
        playwright.fill(searchAgent, text);
    }

}
