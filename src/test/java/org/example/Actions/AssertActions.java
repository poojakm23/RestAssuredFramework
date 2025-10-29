package org.example.Actions;

import io.restassured.response.Response;
import sun.security.mscapi.CPublicKey;

import static org.testng.AssertJUnit.assertEquals;

public class AssertActions {

    public void VerifyStatusCode(Response response){
        assertEquals(String.valueOf(String.valueOf(response.getStatusCode()).startsWith("20")),true,
                "value of the status code is" + response.getStatusCode());
    }

    public void verifyResponseBody(String actual, String expected, String description){
    assertEquals(actual,expected,description);


    }

}
