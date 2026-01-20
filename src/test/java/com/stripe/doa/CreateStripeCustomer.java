package com.stripe.doa;

import io.cucumber.datatable.DataTable;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.stripe.util.DataMapping.readData;
import static com.stripe.util.DataMapping.userProvided;
import static io.restassured.RestAssured.given;

public class CreateStripeCustomer {
    private static RequestSpecification reqSpec;
    private static Response response;
    private static Map<String, String> inputData;

    public static void createCustomer(DataTable dataTable) {
//        .formParam("shipping[address][cities][]", "Parli")
        inputData = new LinkedHashMap<>();
        inputData = readData(dataTable);
        String userName = System.getProperty("stripeUserName");
        reqSpec = given().auth().basic(userName, "")
                .formParam("name", inputData.get("Name"))
                .formParam("email", inputData.get("Email"))
                .formParam("address[line1]", inputData.get("Line1"))
                .formParam("address[line2]", inputData.get("Line2"))
                .formParam("address[city]", inputData.get("City"))
                .formParam("address[country]", inputData.get("Country"))
                .formParam("address[postal_code]", inputData.get("Postal_Code"))
                .formParam("preferred_locales[0]", inputData.get("Preferred_Locales"))
                .formParam("address[state]", inputData.get("State"))
                .formParam("phone", inputData.get("Phone"))
                .formParam("shipping[address][city]", inputData.get("Shipping_City"))
                .formParam("shipping[name]", inputData.get("Shipping_Name"))
                .formParam("description", inputData.get("Description"));

        //.formParam("preferred_locales[0]", inputData.get());
    }

    public static void updateCustomer(DataTable dataTable) {
//        .formParam("shipping[address][cities][]", "Parli")
        inputData = new LinkedHashMap<>();
        inputData = readData(dataTable);
        String userName = System.getProperty("stripeUserName");
        reqSpec = given().auth().basic(userName, "");
        if (userProvided(inputData, "Name")) {
            reqSpec.formParam("name", inputData.get("Name"));
        }
        if (userProvided(inputData, "Email")) {
            reqSpec.formParam("email", inputData.get("Email"));
        }
        if (userProvided(inputData, "Line1")) {
            reqSpec.formParam("address[line1]", inputData.get("Line1"));
        }
        if (userProvided(inputData, "Line2")) {
            reqSpec.formParam("address[line2]", inputData.get("Line2"));
        }
        if (userProvided(inputData, "City")) {
            reqSpec.formParam("address[city]", inputData.get("City"));
        }
        if (userProvided(inputData, "Country")) {
            reqSpec.formParam("address[country]", inputData.get("Country"));
        }
        if (userProvided(inputData, "Postal_Code")) {
            reqSpec.formParam("address[postal_code]", inputData.get("Postal_Code"));
        }
        if (userProvided(inputData, "Preferred_Locales")) {
            reqSpec.formParam("preferred_locales[0]", inputData.get("Preferred_Locales"));
        }
        if (userProvided(inputData, "State")) {
            reqSpec.formParam("address[state]", inputData.get("State"));
        }
        if (userProvided(inputData, "Phone")) {
            reqSpec.formParam("phone", inputData.get("Phone"));
        }
        if (userProvided(inputData, "Shipping_City")) {
            reqSpec.formParam("shipping[address][city]", inputData.get("Shipping_City"));
        }
        if (userProvided(inputData, "Shipping_Name")) {
            reqSpec.formParam("shipping[name]", inputData.get("Shipping_Name"));
        }
        if (userProvided(inputData, "Description")) {
            reqSpec.formParam("description", inputData.get("Description"));
        }
    }

    public static void callCreateCustomerAPI() {
        response = reqSpec.when()
                .post(System.getProperty("stripeURI"));
    }

    public static void callUpdateCustomerAPI(String account) {
        String uri = System.getProperty("stripeURI");
        reqSpec.pathParam("customer_id", account);
        response = reqSpec.log().uri().when().post(uri + "/{customer_id}");
        //response.prettyPrint();
    }

    public static void validateResponse() {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(jsonPath.get("name"), inputData.get("Name"));
        Assert.assertEquals(jsonPath.get("email"), inputData.get("Email"));
        Assert.assertEquals(jsonPath.get("address.line1"), inputData.get("Line1"));
        Assert.assertEquals(jsonPath.get("address.line2"), inputData.get("Line2"));
        Assert.assertEquals(jsonPath.get("address.city"), inputData.get("City"));
        Assert.assertEquals(jsonPath.get("address.country"), inputData.get("Country"));
        Assert.assertEquals(jsonPath.get("address.postal_code"), inputData.get("Postal_Code"));
        Assert.assertEquals(jsonPath.get("preferred_locales[0]").toString().toLowerCase(), inputData.get("Preferred_Locales").toLowerCase());
        Assert.assertEquals(jsonPath.get("address.state"), inputData.get("State"));
        Assert.assertEquals(jsonPath.get("phone"), inputData.get("Phone"));
        Assert.assertEquals(jsonPath.get("shipping.address.city"), inputData.get("Shipping_City"));
        Assert.assertEquals(jsonPath.get("shipping.name"), inputData.get("Shipping_Name"));
        Assert.assertEquals(jsonPath.get("description"), inputData.get("Description"));
    }

    public static void validateUpdatedData() {
        JsonPath jsonPath = response.jsonPath();
        if (userProvided(inputData, "Name")) {
            Assert.assertEquals(jsonPath.get("name"), inputData.get("Name"));
        }
        if (userProvided(inputData, "Email")) {
            Assert.assertEquals(jsonPath.get("email"), inputData.get("Email"));
        }
        if (userProvided(inputData, "Line1")) {
            Assert.assertEquals(jsonPath.get("address.line1"), inputData.get("Line1"));
        }
        if (userProvided(inputData, "Line2")) {
            Assert.assertEquals(jsonPath.get("address.line2"), inputData.get("Line2"));
        }
        if (userProvided(inputData, "City")) {
            Assert.assertEquals(jsonPath.get("address.city"), inputData.get("City"));
        }
        if (userProvided(inputData, "Country")) {
            Assert.assertEquals(jsonPath.get("address.country"), inputData.get("Country"));
        }
        if (userProvided(inputData, "Postal_Code")) {
            Assert.assertEquals(jsonPath.get("address.postal_code"), inputData.get("Postal_Code"));
        }
        if (userProvided(inputData, "Preferred_Locales")) {
            Assert.assertEquals(jsonPath.get("preferred_locales[0]").toString().toLowerCase(), inputData.get("Preferred_Locales").toLowerCase());
        }
        if (userProvided(inputData, "State")) {
            Assert.assertEquals(jsonPath.get("address.state"), inputData.get("State"));
        }
        if (userProvided(inputData, "Phone")) {
            Assert.assertEquals(jsonPath.get("phone"), "Phone");
        }
        if (userProvided(inputData, "Shipping_City")) {
            Assert.assertEquals(jsonPath.get("shipping.address.city"), inputData.get("Shipping_City"));
        }
        if (userProvided(inputData, "Shipping_Name")) {
            Assert.assertEquals(jsonPath.get("shipping.name"), inputData.get("Shipping_Name"));
        }
        if (userProvided(inputData, "Description")) {
            Assert.assertEquals(jsonPath.get("description"), inputData.get("Description"));
        }
    }
}
