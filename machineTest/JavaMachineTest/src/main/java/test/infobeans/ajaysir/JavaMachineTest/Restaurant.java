package test.infobeans.ajaysir.JavaMachineTest;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Restaurant {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int restaurantId ;
	private String name ;
	private String location ;
	private int rating ;
	private Long contactNumber ;
	@OneToMany(cascade=CascadeType.ALL, mappedBy="restaurant")
	private List<FoodItem> foodItem = new ArrayList<>();
	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Restaurant(int restaurantId, String name, String location, int rating, Long contactNumber,
			List<FoodItem> foodItem) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.location = location;
		this.rating = rating;
		this.contactNumber = contactNumber;
		this.foodItem = foodItem;
	}
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public Long getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(Long contactNumber) {
		this.contactNumber = contactNumber;
	}
	public List<FoodItem> getFoodItem() {
		return foodItem;
	}
	public void setFoodItem(List<FoodItem> foodItem) {
		this.foodItem = foodItem;
	}
	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + ", location=" + location + ", rating="
				+ rating + ", contactNumber=" + contactNumber + ", foodItem=" + foodItem + "]";
	}
	

}
