package test.infobeans.ajaysir.JavaMachineTest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class FoodItem {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int foodId;
	private String name;
	private double price;
	private String category;
	private boolean available;
	@ManyToOne
	private Restaurant restaurant;
	public FoodItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public FoodItem(int foodId, String name, double price, String category, boolean available, Restaurant restaurant) {
		super();
		this.foodId = foodId;
		this.name = name;
		this.price = price;
		this.category = category;
		this.available = available;
		this.restaurant = restaurant;
	}
	public int getFoodId() {
		return foodId;
	}
	public void setFoodId(int foodId) {
		this.foodId = foodId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public Restaurant getRestaurant() {
		return restaurant;
	}
	public void setRestaurant(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	@Override
	public String toString() {
		return "FoodItem [foodId=" + foodId + ", name=" + name + ", price=" + price + ", category=" + category
				+ ", available=" + available + "]";
	}
	

}
