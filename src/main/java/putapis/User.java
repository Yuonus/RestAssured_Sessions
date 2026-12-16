package putapis;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class User {

	@JsonProperty("name")
	private String name;

	@JsonProperty("email")
	private String email;

	@JsonProperty("gender")
	private String gender;

	@JsonProperty("status")
	private String status;

	@JsonProperty("id")
	private Integer id;

	public User(String name, String email, String gender, String status) {
		// super(); // remove teh super() keyword
		this.name = name;
		this.email = email;
		this.gender = gender;
		this.status = status;
	}

}
