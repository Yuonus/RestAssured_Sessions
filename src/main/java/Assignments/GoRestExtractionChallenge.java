package Assignments;
import org.testng.annotations.Test;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.util.List;
public class GoRestExtractionChallenge {
	
	@Test
    public void extractAllGoRestUsersTest() {
        
        // 1. Send the Request and capture the Response
        baseURI = "https://gorest.co.in";
        
        Response response = given().log().all()
            .when()
                .get("/public/v2/users/");
                
        // 2. Create the JsonPath parser
        JsonPath js = response.jsonPath();
        
        // 3. Extract the data into Lists
        List<Integer> idList = js.getList("id");
        List<String> nameList = js.getList("name");
        List<String> emailList = js.getList("email");
        List<String> genderList = js.getList("gender");
        List<String> statusList = js.getList("status");
        
        System.out.println("Total users fetched: " + idList.size());
        System.out.println("==================================================");
        
        // 4. Loop through the Lists and print the data
        for (int i = 0; i < idList.size(); i++) {
            
            int id = idList.get(i);
            String name = nameList.get(i);
            String email = emailList.get(i);
            String gender = genderList.get(i);
            String status = statusList.get(i);
            
            System.out.println("ID: " + id + 
                               " | Name: " + name + 
                               " | Email: " + email + 
                               " | Gender: " + gender + 
                               " | Status: " + status);
        }
    }
	
	@Test
    public void extractSingleGoRestUserTest() {
        
        // 1. Send the Request to a specific User ID
        baseURI = "https://gorest.co.in";
        
        Response response = given().log().all()
            .when()
                .get("/public/v2/users/8721962"); // Paste an active ID here
                
        // 2. Create the JsonPath parser
        JsonPath js = response.jsonPath();
        
        // 3. Extract the data directly into primitive variables!
        // Note: We do NOT use getList() here because the response is a single Object { }
        int id = js.getInt("id");
        String name = js.getString("name");
        String email = js.getString("email");
        String gender = js.getString("gender");
        String status = js.getString("status");
        
        // 4. Print the data
        System.out.println("====== Single User Data ======");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("Status: " + status);
    }
	
	 @Test
	    public void testDynamicUserExtraction() {
	        baseURI = "https://gorest.co.in";
	        System.out.println("====== STEP 1: Fetch All Users & Extract an ID ======");
	        // 1. Hit the endpoint that returns the list of all users
	        Response allUsersResponse = given()
	            .when()
	                .get("/public/v2/users/");
	                 
	        JsonPath js1 = allUsersResponse.jsonPath();
	        
	        // 2. Dynamically extract the VERY FIRST ID from the array!
	        int dynamicUserId = js1.getInt("[0].id"); 
	        System.out.println("Dynamically captured ID: " + dynamicUserId);

	        System.out.println("\n====== STEP 2: Use the Dynamic ID in the Next Request ======");
	        // 3. Inject that integer into the next request using .pathParam()
	        Response singleUserResponse = given().log().all()
	            // This acts exactly like Postman's {{userId}}
	            .pathParam("userId", dynamicUserId) 
	        .when().log().all()
	            // REST Assured will magically replace {userId} with the number we extracted!
	            .get("/public/v2/users/{userId}");
	            
	        JsonPath js2 = singleUserResponse.jsonPath();
	        // 4. Extract and print the data to prove it worked!
	        String name = js2.getString("name");
	        String email = js2.getString("email");
	        System.out.println("Success! We fetched data for: " + name + " (" + email + ")");
	    }
	 


}
