package com.product.api;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;

public class ProductLombokTest {

	@Test
	public void getProductTest_WithPOJO_Lombok() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		Response response = given().when().get("/products");
		System.out.println("Status: " + response.getStatusCode());
		System.out.println("Body: " + response.getBody().asString());

		response.then().statusCode(200);

		ObjectMapper mapper = new ObjectMapper(); // Import it from jackson.databind
		ProductLombok product[] = mapper.readValue(response.getBody().asString(), ProductLombok[].class);
		for (ProductLombok p : product) {
			System.out.println("ID: " + p.getId());
			System.out.println("Title: " + p.getTitle());
			System.out.println("Price: " + p.getPrice());
			System.out.println("Description: " + p.getDescription());
			System.out.println("Category: " + p.getCategory());
			System.out.println("Image: " + p.getImage());
			// Printing the rating part
			System.out.println("Rate: " + p.getRating().getRate());
			System.out.println("Count: " + p.getRating().getCount());
			System.out.println("------------------------");
		}
	}

}
