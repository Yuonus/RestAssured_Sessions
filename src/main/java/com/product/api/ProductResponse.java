package com.product.api;

public class ProductResponse {
	
	/*    		POJO Class
	 	We write the following in POJO Class
	 		1: Private class/instance variables
	 		2: Public Constructor
	 			Two types of constructors we will create
	 				a: Default Constructor: public className()
	 				b: Parameterized Constructor: public className(parameter)
	 		3: Public Getters and Setters
	 	
	 	QUESTION: Why do we need a Default Constructor?
			The main reason for creating a Default Constructor in a POJO class is to allow Jackson to instantiate an object without passing any arguments during JSON de-serialization.
			Once the object is created, Jackson can populate its instance variables using the corresponding setters.
			Note: If we explicitly create a Parameterized Constructor, Java will no longer provide the Default Constructor automatically.
			Therefore, when using the traditional POJO approach with Jackson, we should explicitly create a Default Constructor along with the Parameterized Constructor.
			The Parameterized Constructor is useful when we want to create an object and initialize its instance variables by passing values directly.
			
			Teaching tip: Make sure students understand that the default constructor is not required simply because we are creating a POJO. 
			It is commonly needed because of the way Jackson instantiates traditional POJOs during deserialization.
		
	 	Implementation Steps:
	 	1: Class Variables: Let's copy the first response object as all the others are having the same properties
	 	    {
		        "id": 1,
		        "title": "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
		        "price": 109.95,
		        "description": "Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve, your everyday",
		        "category": "men's clothing",
		        "image": "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
		        "rating": {
		            "rate": 3.9,
		            "count": 120
		        }
    		},
    	2: Creating the Default Constructor and parameterized constructor
    	3: Public Getters and Setters
	 	
	 */
	
	private int id;
	private String title;
	private double price;
	private String description;
	private String category;
	private String image;
	
	/* 		Now, how do we declare/create the variable for "rating" when it contains two different properties?
			    "rating": {
			        "rate": 3.9,
			        "count": 120
			    }
			For this type of data structure, where one JSON object contains multiple properties,
			we need to use and create a different class as its data type.
			
			We will maintain a reference variable of the Rating class (private Rating rating;) and define/create the Rating class
			to represent this nested JSON object.
			
			Since the JSON object name is "rating", I prefer to name the class Rating.
			Now, when creating the Rating class, we have two options:
			    a: Create a separate class in the package "com.product.api".
			    b: Create the class inside the ProductResponse class (Nested Class).
			Which option is better? I will go with option b.
			The reason is that if we have multiple nested data structures like rating, creating a separate
			class for each one could result in having too many classes in the package structure.
			Therefore, it is better to create public static nested classes for such data structures
			when they are only needed within the parent POJO.
			Note: Create the nested class after the constructors and getters and setters.
	 */
	private Rating rating;
	
	// 2: Creating the default constructor
	public ProductResponse () {}
	
	// 2.a: Creating the Parameterized constructor to initialize the private instance variables
	public ProductResponse(int id, String title, double price, String description, String category, String image,
			Rating rating) {
		// super(); // We don't need the super() 
		this.id = id;
		this.title = title;
		this.price = price;
		this.description = description;
		this.category = category;
		this.image = image;
		this.rating = rating;
	}

	// 3: Public Getters and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public Rating getRating() {
		return rating;
	}

	public void setRating(Rating rating) {
		this.rating = rating;
	}
	
	
	// Creating the Rating class (inner class)
	public static class Rating{
		/* 	Now inside the Rating class, create two variables: 
		 	One for rate and another for count.
		 	   "rating": {
		            "rate": 3.9,
		            "count": 120
		        }
		 */
		
		private double rate;
		private int count;
		
		//2: Create Constructors
		public Rating() {}

		public Rating(double rate, int count) {
			this.rate = rate;
			this.count = count;
		}

		// Getters and Setters
		public double getRate() {
			return rate;
		}

		public void setRate(double rate) {
			this.rate = rate;
		}

		public int getCount() {
			return count;
		}

		public void setCount(int count) {
			this.count = count;
		}
		
	}	

}
