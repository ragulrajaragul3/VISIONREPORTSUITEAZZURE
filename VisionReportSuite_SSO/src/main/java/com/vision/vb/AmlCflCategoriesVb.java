package com.vision.vb;

public class AmlCflCategoriesVb extends CommonVb {

	private String country = "";
	private String leBook = "";
	private String categoryId = "";
	private String categoryDescription = "";
	private int categoryStatusNt;
	private int categoryStatus;

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getLeBook() {
		return leBook;
	}

	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryDescription() {
		return categoryDescription;
	}

	public void setCategoryDescription(String categoryDescription) {
		this.categoryDescription = categoryDescription;
	}

	public int getCategoryStatusNt() {
		return categoryStatusNt;
	}

	public void setCategoryStatusNt(int categoryStatusNt) {
		this.categoryStatusNt = categoryStatusNt;
	}

	public int getCategoryStatus() {
		return categoryStatus;
	}

	public void setCategoryStatus(int categoryStatus) {
		this.categoryStatus = categoryStatus;
	}

}
