package com.stripe.stirpesteps;

import com.stripe.doa.CreateStripeCustomer;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateCustomerSteps {
    @Given("user create customer using below data")
    public void userCreateCustomer(DataTable dataTable){
        CreateStripeCustomer.createCustomer(dataTable);
    }

    @Given("user update customer using below data")
    public void userUpdateCustomer(DataTable dataTable){
        CreateStripeCustomer.updateCustomer(dataTable);
    }

    @When("user call create customer API")
    public void userCallCreateCustomerAPI(){
        CreateStripeCustomer.callCreateCustomerAPI();
    }

    @When("user call update customer API for {string}")
    public void userCallUpdateCustomerAPI(String account){
        CreateStripeCustomer.callUpdateCustomerAPI(account);
    }

    @Then("user validate the response")
    public void userValidateResponse(){
        CreateStripeCustomer.validateResponse();
    }

    @Then("user validate the updated data")
    public void userValidateUpdatedData(){
        CreateStripeCustomer.validateUpdatedData();
    }




}
