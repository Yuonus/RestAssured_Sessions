package pojo;

public class Credentials {

	// 1: The POJO class should contain exactly the same fields as the payload that we want to send in the POST request.
	private String username;
	private String password;

	// Do not initialize the instance variables with hardcoded values because the username and password may vary. Let the user provide their own values.
	// private String userName = "admin";
	// private String password = "password123"

	// 2: How can we assign values to the instance variables?
	// As we know from Java, we can create a constructor to initialize them.
	// Right-click > Source > Generate Constructor using Fields
	public Credentials(String username, String password) {
		super(); // Remove the super keyword because it is not required here.
		this.username = username;
		this.password = password;
	}

	// 3: Creating getters and setters. Why? To access and modify the values of the private instance variables.
	// Right-click > Source > Generate Getters and Setters
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
