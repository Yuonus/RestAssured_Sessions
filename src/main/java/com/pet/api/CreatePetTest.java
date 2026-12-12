package com.pet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pet.api.PetLombok.Category;
import com.pet.api.PetLombok.Tag;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;

public class CreatePetTest {

	// Traditional Object Creation Approach
	@Test
	public void createPetTest() {
		RestAssured.baseURI = "https://petstore.swagger.io";
		
		/*
		 Traditional Way of Object Creation
		
		 1: Create the object of the PetLombok class.
		 2: How do we pass the second parameter, which is the "Category object", to the PetLombok constructor?
		 	We first need to create an object of the inner Category class,
		 	supply its values, and then pass its reference variable to the PetLombok constructor.
		 		Category category = new Category(1, "Dogs");
	
		 3: How do we supply the photoUrls?
		 	We need to create a List<String> containing the photo URLs and then pass it to the PetLombok constructor.
		 4: How do we add the List<Tag> to the PetLombok object?
		 	First, we create an object of the Tag class.
			Next, we create a List<Tag> and add the Tag object to it.
			Finally, we pass the List<Tag> reference to the PetLombok constructor.
		*/
		
		Category category = new Category(1, "Dogs");
		List<String> photoUrls = Arrays.asList("https://example.com/husky.jpg", "https://example.com/husky2.jpg");
		// We can also use the ArrayList approach that we learned in Java.
		// However, using Arrays.asList() is shorter and easier when initializing a list with predefined values.
		// ArrayList<String> photoUrls = new ArrayList<>();
		// photoUrls.add("https://example.com/husky.jpg");
		// photoUrls.add("https://example.com/husky2.jpg");
		Tag tag = new Tag(2, "Hunter");
		List<Tag> tags = Arrays.asList(tag);
		
		// If you have two tags -- as we had in the manual part
		// Tag tag1 = new Tag(2, "Hunter");
		// Tag tag2 = new Tag(3, "Max");
		// List<Tag> tags = Arrays.asList(tag1, tag2);
		
		PetLombok pet = new PetLombok(200, category, "Husky", photoUrls, tags, "available");
		// We dont have no header in this call, so we will ignore it
		Response response = given()
			.contentType(ContentType.JSON)
				.body(pet) // Serialization happens here
				.when()
					.post("/v2/pet");
		
		// To print the response body
		response.prettyPrint();
		
		// Assertions
		response.then().statusCode(200);
		// Verify the Pet ID
		int petId = response.jsonPath().getInt("id");
		Assert.assertEquals(pet.getId(), petId);
		// Verify the Pet Name
		Assert.assertEquals(pet.getName(), response.jsonPath().getString("name"));
		// Verify the Pet Status
		Assert.assertEquals(pet.getStatus(), response.jsonPath().getString("status"));
		// Verify the Category Name
		Assert.assertEquals(pet.getCategory().getName(), response.jsonPath().getString("category.name"));
		// Verify the Photo URLs
		Assert.assertEquals(pet.getPhotoUrls(), response.jsonPath().getList("photoUrls"));
		// Verify the Tag Name
		Assert.assertEquals(pet.getTags().get(0).getName(),response.jsonPath().getString("tags[0].name"));
		// Verify the Tag ID
		Assert.assertEquals(pet.getTags().get(0).getId(), response.jsonPath().getInt("tags[0].id"));
		

		
		/* 	We are done with the serialization that happened at ".body(pet)".
		 	Now we have to implement the de-serialization.
		 	1: For de-serialization, we have to use the ObjectMapper class.
		 */
		
		ObjectMapper mapper = new ObjectMapper();
		PetLombok petResponse = mapper.readValue(response.getBody().asString(), PetLombok.class);
		System.out.println("Pet ID: " + petResponse.getId());
		System.out.println("Pet name: " + petResponse.getName());
		System.out.println("Pet Status: " + petResponse.getStatus());
		System.out.println("Pet Category ID: " + petResponse.getCategory().getId());
		System.out.println("Pet Category Name: " + petResponse.getCategory().getName());
		System.out.println("Pet PhotoUrls: " + petResponse.getPhotoUrls()); // We can print ArrayList directly, or we use the for-each loop as well.
		System.out.println("Pet Tags ID: " + petResponse.getTags().get(0).getId());
		System.out.println("Pet Tags Name: " + petResponse.getTags().get(0).getName());
		// If you have the second tag, as we had in the manual Postman part, then you can print it like this.
		// System.out.println("Pet Tags ID: " + petResponse.getTags().get(1).getId());
		// System.out.println("Pet Tags Name: " + petResponse.getTags().get(1).getName());
		
		// Assertions against Response Body --> pet vs. petResponse 
		Assert.assertEquals(pet.getId(), petResponse.getId());
		Assert.assertEquals(pet.getName(), petResponse.getName());
		Assert.assertEquals(pet.getStatus(), petResponse.getStatus());
		
		Assert.assertEquals(pet.getCategory().getId(), petResponse.getCategory().getId());
		Assert.assertEquals(pet.getCategory().getName(), petResponse.getCategory().getName());
		
		Assert.assertEquals(pet.getPhotoUrls(), petResponse.getPhotoUrls());
		
		Assert.assertEquals(pet.getTags().get(0).getId(), petResponse.getTags().get(0).getId());
		Assert.assertEquals(pet.getTags().get(0).getName(), petResponse.getTags().get(0).getName());
	
	}
	
	/* 			Implementing the same task using the Builder Pattern

		1: To implement the Builder Pattern, we first need to add the @Builder annotation to the PetLombok class.
		   And don't forget to add the @Builder annotation to both the parent and child classes.
		2: Create another @Test (test case) named createPet_WithBuilderPattern_Test().
		   Simply copy and paste the createPetTest() method, change its name to the one suggested above,
		   and make the necessary modifications to convert it to the Builder Pattern.
		3: Remove all the traditional object declarations:
			   a: new Category()
			   b: List<String> photoUrls
			   c: new Tag()
			   d: List<Tag> tags
			   e: new PetLombok()
		4: Before implementing the Builder Pattern for the master class (PetLombok), first implement
		   the Builder Pattern objects for the inner classes.
		   Then supply their reference variables to the master class (PetLombok) Builder object.
		5: How would you pass the Category to the master PetLombok Builder object?
		   Implement the Builder Pattern object for the inner Category class and pass its reference variable to the master class 
		   object as the value.
		6: How will you supply the photo URLs to the photoUrls() method?
		   You have two options:
		       a: Create a separate ArrayList and pass its holding variable name to the photoUrls() method.
		       b: Directly use the asList() method inside the photoUrls() method and supply the values.
		7: How would you pass the tags to the master PetLombok Builder object?
		   Implement the Builder Pattern object for the inner Tag class and pass its reference variable
		   to the master class object as the value.
		   If you want to add multiple tags, create a separate Builder object for each tag and pass
		   both objects to the ArrayList.
		8: The rest of the code will remain unchanged.
		9: Run the test using the Builder Pattern.
	*/
	
	@Test
	public void createPet_WithBuilderPattern_Test() {
		RestAssured.baseURI = "https://petstore.swagger.io";
	
		// Builder Pattern
		
		Category category = new Category.CategoryBuilder()
			.id(1)
			.name("Dogs")
			.build();
		
		Tag tag1 = new Tag.TagBuilder()
			.id(2)
			.name("Hunter")
			.build();
		
		/*		I want to add the second tag too.
		 	1: To add the second tag, you will have to create separate Builder objects for the tags.
		 	2: Remember, you cannot add two tags using one single Builder object. If you try to do so, the second tag will 
		 	   override the first tag, and you will get the ArrayIndexOutOfBoundsException when trying to access the second tag. 
		 	   The below implementation is incorrect:
			 		Tag tag = new Tag.TagBuilder()
					.id(2)
					.name("Hunter")
					.id(3)
					.name("Alaskan Blue Eyes Husky")
					.build();
			3: Finally, pass both tag1 and tag2 to the ArrayList.
		 
		 */
		Tag tag2 = new Tag.TagBuilder()
			.id(3)
			.name("Alaskan Blue Eyes Husky")
			.build();
		

		
		PetLombok pet = new PetLombok.PetLombokBuilder()
			.id(100)
			.category(category)
			.name("Husky")
			// Remember that you can also create the ArrayList separately and pass its holder variable name to the photoUrls() method.
			.photoUrls(Arrays.asList("https://example.com/husky.jpg", "https://example.com/husky2.jpg"))
			//.tags(tag)
			// Adding the tags like (.tags(tag) will not work as the tags are ArrayList so we have to supply it as the ArrayList
			.tags(Arrays.asList(tag1, tag2))
			.status("available")
			.build();
		
		// Rest of the below code will remain unchanged
		Response response = given()
			.contentType(ContentType.JSON)
				.body(pet) // Serialization happens here
				.when()
					.post("/v2/pet");
		
		// To print the response body
		response.prettyPrint();
		
		// Assertions
		response.then().statusCode(200);
		// Verify the Pet ID
		int petId = response.jsonPath().getInt("id");
		Assert.assertEquals(pet.getId(), petId);
		// Verify the Pet Name
		Assert.assertEquals(pet.getName(), response.jsonPath().getString("name"));
		// Verify the Pet Status
		Assert.assertEquals(pet.getStatus(), response.jsonPath().getString("status"));
		// Verify the Category Name
		Assert.assertEquals(pet.getCategory().getName(), response.jsonPath().getString("category.name"));
		// Verify the Photo URLs
		Assert.assertEquals(pet.getPhotoUrls(), response.jsonPath().getList("photoUrls"));
		// Verify the Tag Name
		Assert.assertEquals(pet.getTags().get(0).getName(),response.jsonPath().getString("tags[0].name"));
		// Verify the Tag ID
		Assert.assertEquals(pet.getTags().get(0).getId(), response.jsonPath().getInt("tags[0].id"));
		

		
		/* 	We are done with the serialization that happened at ".body(pet)".
		 	Now we have to implement the de-serialization.
		 	1: For de-serialization, we have to use the ObjectMapper class.
		 */
		
		ObjectMapper mapper = new ObjectMapper();
		PetLombok petResponse = mapper.readValue(response.getBody().asString(), PetLombok.class);
		System.out.println("Pet ID: " + petResponse.getId());
		System.out.println("Pet name: " + petResponse.getName());
		System.out.println("Pet Status: " + petResponse.getStatus());
		System.out.println("Pet Category ID: " + petResponse.getCategory().getId());
		System.out.println("Pet Category Name: " + petResponse.getCategory().getName());
		System.out.println("Pet PhotoUrls: " + petResponse.getPhotoUrls()); // We can print ArrayList directly, or we use the for-each loop as well.
		System.out.println("Pet Tags ID: " + petResponse.getTags().get(0).getId());
		System.out.println("Pet Tags Name: " + petResponse.getTags().get(0).getName());
		
		// Assertions against Response Body --> pet vs. petResponse 
		Assert.assertEquals(pet.getId(), petResponse.getId());
		Assert.assertEquals(pet.getName(), petResponse.getName());
		Assert.assertEquals(pet.getStatus(), petResponse.getStatus());
		
		Assert.assertEquals(pet.getCategory().getId(), petResponse.getCategory().getId());
		Assert.assertEquals(pet.getCategory().getName(), petResponse.getCategory().getName());
		
		Assert.assertEquals(pet.getPhotoUrls(), petResponse.getPhotoUrls());
		
		Assert.assertEquals(pet.getTags().get(0).getId(), petResponse.getTags().get(0).getId());
		Assert.assertEquals(pet.getTags().get(0).getName(), petResponse.getTags().get(0).getName());
		
		Assert.assertEquals(pet.getTags().get(1).getId(), petResponse.getTags().get(1).getId());
		Assert.assertEquals(pet.getTags().get(1).getName(), petResponse.getTags().get(1).getName());
	
	}
}
