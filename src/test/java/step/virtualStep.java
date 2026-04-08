package step;

import core.Driver;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import page.virualPage;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class virtualStep {

    private WebDriver driver;
    private virualPage page;

    public virtualStep() {
        driver = Driver.getDriver();
        page = new virualPage(driver);
    }

    @Given("que estou na pagina inicial")
    public void queEstouNaPaginaInicial() {
        driver.get("https://www.estantevirtual.com.br/");
    }

    @When("quando pesquisar")
    public void quandoPesquisarEComprarUmProduto() {
        page.inputSearch("dicionario");
        page.btnSelect();
    }

    @And("comprar um produto")
    public void comprarUmProduto() {
        page.btnView();
        page.btnCard();
        page.inputEmail("tester123@gmail.com");
        page.btnSend();
    }

    @And("vou criar uma conta no site")
    public void vouCriarUmaContaNoSite(DataTable table) {

        Map<String, String> data = table.asMap(String.class, String.class);

        page.inputEmail("tester123@gmail.com");
        page.btnSend();
        page.inputName("tester123");
        page.inputLastName("da silva");


        String[] date = data.get("date of birth").split(" ");
        String day = date[0];
        String month = convertMonth(date[1]);
        String year = date[2];

        page.selectedAge(day, month, year);



        page.inputCpf("12345678901");
        page.inputHomePhone("11999999999");
        page.inputCep("01001000");



        String streetTypeNumber = data.get("street type");
        String streetType = convertStreetType(streetTypeNumber);
        page.selectedStreetType(streetType);

        page.inputNeighborhood("Centro");


        String stateNumber = data.get("state");
        String state = convertState(stateNumber);
        page.selectedState(state);

        page.inputCity("São Paulo");
        page.inputPassword("Tester1234");

        page.btnPrivacy();
        page.btnCreate();
    }

    private String convertMonth(String monthNumber) {

        int month = Integer.parseInt(monthNumber);

        switch (month) {
            case 1: return "January";
            case 2: return "February";
            case 3: return "March";
            case 4: return "April";
            case 5: return "May";
            case 6: return "June";
            case 7: return "July";
            case 8: return "August";
            case 9: return "September";
            case 10: return "October";
            case 11: return "November";
            case 12: return "December";
            default: throw new IllegalArgumentException("Mês inválido");
        }
    }

    private String convertStreetType(String streetNumber) {

        int street = Integer.parseInt(streetNumber);

        switch (street) {
            case 1: return "Rua";
            case 2: return "Avenida";
            case 3: return "Travessa";
            default: throw new IllegalArgumentException("Tipo de rua inválido");
        }
    }

    private String convertState(String stateNumber) {

        int state = Integer.parseInt(stateNumber);

        switch (state) {
            case 1: return "São Paulo";
            case 2: return "Rio de Janeiro";
            case 3: return "Minas Gerais";
            default: throw new IllegalArgumentException("Estado inválido");
        }
    }

    @Then("poderiei comprar meu produto")
    public void poderieiComprarMeuProduto() {

    }
}