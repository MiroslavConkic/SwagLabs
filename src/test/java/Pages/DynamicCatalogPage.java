package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DynamicCatalogPage extends BaseTest {

    public DynamicCatalogPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "dynamic_catalog_card")
    public List<WebElement> dynamicProductCard;

    @FindBy(css = ".dynamic_catalog_card img")
    public WebElement dynamicProductCardImage;

    @FindBy(className = "dynamic_catalog_spinner")
    public WebElement spinner;
}
