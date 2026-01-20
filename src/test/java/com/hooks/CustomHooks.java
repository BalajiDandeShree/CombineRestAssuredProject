package com.hooks;

import com.w2a.util.PropertyReader;
import io.cucumber.java.Before;
import io.restassured.RestAssured;

public class CustomHooks {

    @Before
    public void setUp()throws Exception{
        // cleanUp();
        PropertyReader.loadProperties(PropertyReader.CONFIG_PROPERTIES_FILE);
        RestAssured.baseURI = System.getProperty("baseURI");
        String uri = RestAssured.baseURI;
        System.out.println();

    }
}
