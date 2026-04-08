package map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class virtualMap {

    private WebDriver driver;

    public virtualMap(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public By btnCard = By.xpath("//div[2]/div[1]/div[1]/button[1]//span");

    @FindBy(name="search")
    public WebElement inputSearch;

    @FindBy(css = ".product-item__link.smarthint-tracking-card")
    public WebElement btnSelect;

    @FindBy(xpath = "/html/body/div[1]/section/div/div[2]/div[2]/div/div/div[2]/div/div/div[4]/div[3]/div/button")
    public WebElement btnView;

    //@FindBy(xpath = "//section/div/div[2]//button")
    //public WebElement btnCard;

    @FindBy(css = ".summary__actions--finish")
    public WebElement btnContinue;

    @FindBy(name = "email")
    public WebElement inputEmail;

    @FindBy(xpath = "//section[2]/div[1]//button")
    public WebElement btnSend;

    @FindBy(id="name")
    public WebElement inputName;

    @FindBy(id="lastName")
    public WebElement inputLastName;

    @FindBy(id="dayOfBirth")
    public WebElement selectedBirthday;

    @FindBy(id="monthOfBirth")
    public WebElement selectedMonthOfBirth;

    @FindBy(id="yearOfBirth")
    public WebElement selectedYearOfBirth;

    @FindBy(id="cpf")
    public WebElement inputCpf;

    @FindBy(id="homePhone")
    public WebElement inputHomePhone;

    @FindBy(id="zipCode")
    public WebElement inputCep;

    @FindBy(id="streetType")
    public WebElement selectedStreetType;

    @FindBy(id="neighborhood")
    public WebElement inputNeighborhood;

    @FindBy(id="state")
    public WebElement selectedState;

    @FindBy(id="city")
    public WebElement inputCity;

    @FindBy(id="password")
    public WebElement inputPassword;

    @FindBy(id="privacy")
    public WebElement btnPrivacy;

    @FindBy(css = "[qa-auto='gift-wrapping-select-button']")
    public WebElement btnCreate;

}
