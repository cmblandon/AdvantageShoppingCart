package co.com.stepDefinitions;

import co.com.drivers.Drivers;
import co.com.pageObjects.Home_Page;
import co.com.pageObjects.LogIn_Page;
import co.com.pageObjects.Registration_Page;
import cucumber.api.DataTable;
import cucumber.api.PendingException;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.util.List;
import java.util.Map;

public class UserRegistrationSteps extends Drivers {
    Home_Page home_page;
    LogIn_Page logIn_page;
    Registration_Page registration_page;

    //Background
    @Given("^El usuario ingresa al sitio (.*)$")
    public void el_usuario_ingresa_al_sitio_http_advantageonlineshopping_com(String url) {
        web().get(url);
    }

    @Given("^El usuario ingresa a la opcion registro$")
    public void el_usuario_ingresa_a_la_opcion_registro() {
        home_page = new Home_Page(useDriver());
        home_page.MenuUser();
        logIn_page = new LogIn_Page(useDriver());
        logIn_page.LinkCreateNewAccount();
    }

    @When("^Ingresa todos los campos del formulario$")
    public void ingresa_todos_los_campos_del_formulario(DataTable arg1) {
        registration_page = new Registration_Page(useDriver());
        List<Map<String, String>> data = arg1.asMaps(String.class, String.class);
        int num = data.size();
        for (int i = 0; i<= num -1; i++) {
            registration_page.setUserName();
            registration_page.setUserEmail();
            registration_page.setUserPassword(data.get(i).get("password"));
            registration_page.setConfirmPassword(data.get(i).get("confirmPassword"));
            registration_page.setFirst_name(data.get(i).get("first_name"));
            registration_page.setLastName(data.get(i).get("last_name"));
            registration_page.setPhoneNumber(data.get(i).get("phone_number"));
            registration_page.setCountry(data.get(i).get("country"));
            registration_page.setCity(data.get(i).get("city"));
            registration_page.setAddress(data.get(i).get("address"));
            registration_page.setProvince(data.get(i).get("region"));
            registration_page.setPostalCode(data.get(i).get("postal_code"));
            registration_page.setTermsAndConditions();
        }
    }

    @When("^Presiona el boton REGISTER$")
    public void presiona_el_boton_REGISTER() {
        registration_page.setRegisterButton();
    }

    @Then("^Se crea el nuevo usuario$")
    public void se_crea_el_nuevo_usuario() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
