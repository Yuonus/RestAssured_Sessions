package com.pet.api;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PetLombok {
	
	/*
 	Creating the instance variables
			 {
			    "id": 200,
			    "category": {
			        "id": 1,
			        "name": "Dogs"
			    },
			    "name": "Husky",
			    "photoUrls": [
			        "https://example.com/husky.jpg",
			        "https://example.com/husky2.jpg"
			    ],
			    "tags": [
			        {
			            "id": 2,
			            "name": "Hunter"
			        }
			    ],
			    "status": "available"
			}
	 */

	private Integer id;
	private Category category;
	private String name;
	private List<String> photoUrls;
	private List<Tag> tags;
	private String status;

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Category {
		private Integer id;
		private String name;
	}

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Tag {
		// Note: In the manual testing (Postman), I had two dogs in the tags, but in automation, I removed one of them.
		private Integer id;
		private String name;
	}


}
