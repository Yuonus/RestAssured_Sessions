package com.user.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
 
	// private instance variables
//	{
//	    "name": "Sabawoon Yuonus",
//	    "email": "{{email}}",
//	    "gender": "male",
//	    "status": "active"
//	}
//   As we know, the names of our instance variables should be exactly the same as the property names coming from the request body.
//   Otherwise, we may encounter mapping issues.
//	private String name;
//	private String email;
//	private String gender;
//	private String status;
	
    /*
	    What if I want to define my own custom names for the instance variables?
	    If you want to define your own custom names for the instance variables,
	    then you will have to use the @JsonProperty() annotation and provide the actual JSON property names.
	
	    Note: You will have to write the exact property name coming from the JSON response inside the annotation and then 
	    provide your own custom name for the instance variable.
		    For example:
		        @JsonProperty("name")
		        private String userName;
	    Question:
	    When we create a POJO out of this JSON, which name will be considered:
	    "name" or "userName"?
	    It will be "userName" because that is the name of our Java instance
	    variable, whereas "name" is the actual JSON property name used for mapping.
	
	    However, writing annotation may cause some confusion and require extra lines of code.
	    So, it is better to stick with the same names that come from the request JSON body.
	
	    But if you still want to use the @JsonProperty() annotation, then to
	    avoid confusion between "name" and "userName", use the same property
	    names from the request body in both the annotation and the instance variables.
   */
	
	@JsonProperty("name")
	private String name;
	
	@JsonProperty("email")
	private String email;
	
	@JsonProperty("gender")
	private String gender;
	
	@JsonProperty("status")
	private String status;
	
    /*
	    As we decided during the architecture explanation of this automation
	    challenge, we will not create a separate POJO class for the response body.
	    This is because the response contains only one additional attribute, "id", which is automatically generated 
	    on the server side. The rest of the attributes are exactly the same.
	    Therefore, we will also handle the response "id" in this same POJO class.
	    And please remember one thing: whenever you are creating POJO classes,
	    always try to use wrapper classes instead of primitive data types.
	    Why?
   */
	
	// private Integer id;
	// to do the mapping
	@JsonProperty("id")
	private Integer id;

    /*
	    The POJO is ready!
	    We don't have to worry about creating the default constructor, argument constructor, getters, and setters.
	    Lombok will take care of them automatically.
	    
	 Creating a custom constructor to ignore the id attribute during user creation.
     To create this constructor, follow these steps:
     Right-click on the screen > Source > Generate Constructor using Fields... > Exclude the id attribute.
     This will generate a custom constructor that accepts all the required attributes except id.
     Note: We don't need to provide the id when creating a user because the server will generate it automatically.
   */

	public User(String name, String email, String gender, String status) {
		// super(); // remove teh super() keyword
		this.name = name;
		this.email = email;
		this.gender = gender;
		this.status = status;
	}
	
}
