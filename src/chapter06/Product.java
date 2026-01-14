package chapter06;

public class Product {
	String name;
	int price;
	double discountRate;
	
	public Product() {
		
	}
	
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	public Product(String name, int price, float discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	public int getDiscountPrice() {
		return (int)(price -(price*discountRate));
	}
	public void showInfo() {
		System.out.println("상품이름: "+name+" 가격: "+price+" 할인: "+discountRate + " 할인된 가격: "+getDiscountPrice());
	}
}


