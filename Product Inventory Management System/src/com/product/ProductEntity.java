package com.product;

public class ProductEntity {

	private long id;
	private String name;
	private String category;
	private double price;
	private String mfgDate;
	private String expDate;

	public ProductEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProductEntity(long id, String name, String category, double price, String mfgDate, String expDate) {
		super();
		this.id = id;
		this.name = name;
		this.category = category;
		this.price = price;
		this.mfgDate = mfgDate;
		this.expDate = expDate;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getMfgDate() {
		return mfgDate;
	}

	public void setMfgDate(String mfgDate) {
		this.mfgDate = mfgDate;
	}

	public String getExpDate() {
		return expDate;
	}

	public void setExpDate(String expDate) {
		this.expDate = expDate;
	}

	@Override
	public String toString() {
		return "ProductEntity [id=" + id + ", name=" + name + ", category=" + category + ", price=" + price
				+ ", mfgDate=" + mfgDate + ", expDate=" + expDate + "]";
	}

}
