package page;

import core.Driver;
import map.virtualMap;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static core.Driver.wait;

public class virualPage {

    private WebDriver driver;
    private virtualMap map;

    public virualPage(WebDriver driver) {
        this.driver = driver;
        this.map = new virtualMap(driver);
    }

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void type(WebElement element, String text) {
        getWait().until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    private void click(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);


        getWait().until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void inputSearch(String text) {
        type(map.inputSearch, text);
        map.inputSearch.sendKeys(Keys.ENTER);
    }

    public void btnSelect() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", map.btnSelect);
        map.btnSelect.click();
    }

    public void btnView() {
        click(map.btnView);
    }

    public void btnCard() {
        getWait().until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(map.btnCard)
        )).click();
    }

    public void inputEmail(String email) {
        type(map.inputEmail, email);
    }

    public void btnSend() {
        click(map.btnSend);

    }

    public void inputName(String text) {
        type(map.inputName, text);
        Driver.waitTime(5);
    }

    public void inputLastName(String text) {
        type(map.inputLastName, text);
    }

    public void selectedAge(String day, String month, String year) {
        new Select(map.selectedBirthday).selectByVisibleText(day);
        new Select(map.selectedMonthOfBirth).selectByVisibleText(month);
        new Select(map.selectedYearOfBirth).selectByVisibleText(year);
    }

    public void inputCpf(String number) {
        type(map.inputCpf, number);
    }

    public void inputHomePhone(String phone) {
        type(map.inputHomePhone, phone);
    }

    public void inputCep(String number) {
        type(map.inputCep, number);
    }

    public void selectedStreetType(String street) {
        new Select(map.selectedStreetType).selectByVisibleText(street);
    }

    public void inputNeighborhood(String bairro) {
        type(map.inputNeighborhood, bairro);
    }

    public void selectedState(String state) {
        new Select(map.selectedState).selectByVisibleText(state);
    }

    public void inputCity(String cidade) {
        type(map.inputCity, cidade);
    }

    public void inputPassword(String text) {
        type(map.inputPassword, text);
    }

    public void btnPrivacy() {
        click(map.btnPrivacy);
    }

    public void btnCreate() {
        click(map.btnCreate);
    }


}