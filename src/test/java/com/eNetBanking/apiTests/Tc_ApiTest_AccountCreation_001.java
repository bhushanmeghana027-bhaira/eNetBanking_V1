package com.eNetBanking.apiTests;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class Tc_ApiTest_AccountCreation_001 {
	static String baseUri = "https://parabank.parasoft.com/parabank/services/bank";
	static String username = "userbNJ";
	static String password = "Demo#1223";
 
	static String customerId;
	static String existingAccountId;
 
	@Test(priority = 1)
	public void loginAndFetchCustomerId() {
		Response response = given()
				.baseUri(baseUri)
				.accept("application/json")
			.when()
				.get("/login/" + username + "/" + password)
			.then()
				.statusCode(200)
				.extract().response();
 
		System.out.println("Login response: " + response.asString());
 
		customerId = response.jsonPath().getString("id");
		System.out.println("Logged in customer ID: " + customerId);
 
		Assert.assertNotNull(customerId, "Customer ID not returned from login API!");
	}
 
	@Test(priority = 2, dependsOnMethods = "loginAndFetchCustomerId")
	public void fetchExistingAccountId() {
		Response response = given()
				.baseUri(baseUri)
				.accept("application/json")
			.when()
				.get("/customers/" + customerId + "/accounts")
			.then()
				.statusCode(200)
				.extract().response();
 
		System.out.println("Accounts response: " + response.asString());
 
		existingAccountId = response.jsonPath().getString("[0].id");
		System.out.println("Existing account ID to fund the new account from: " + existingAccountId);
 
		Assert.assertNotNull(existingAccountId, "No existing accounts found for this customer!");
	}
 
	@Test(priority = 3, dependsOnMethods = "fetchExistingAccountId")
	public void verifyCreateNewAccount() {
		String payload = "{"
				+ "\"customerId\": " + customerId + ","
				+ "\"newAccountType\": \"SAVINGS\","
				+ "\"fromAccountId\": " + existingAccountId
				+ "}";
 
		System.out.println("Request payload: " + payload);
 
		Response response = given()
				.baseUri(baseUri)
				.accept("application/json")
				.contentType("application/json")
				.body(payload)
			.when()
				.post("/customers/" + customerId + "/accounts")
			.then()
				.statusCode(200)
				.extract().response();
 
		System.out.println("Create account response: " + response.asString());
 
		String newAccountId = response.jsonPath().getString("id");
		System.out.println("New account created with ID: " + newAccountId);
 
		Assert.assertNotNull(newAccountId, "New account ID not returned in response!");
		Assert.assertFalse(newAccountId.isEmpty(), "New account ID is empty!");
	}
}
