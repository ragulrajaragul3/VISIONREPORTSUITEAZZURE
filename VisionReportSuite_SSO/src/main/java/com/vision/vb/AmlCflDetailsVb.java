package com.vision.vb;

public class AmlCflDetailsVb extends CommonVb {
	
	public String country;
	public String leBook;
	private String referenceId = "";
	private String categoryId = "";
	private String assessmentId = "";
	private String assessFlag = "";
	private String sfiDescription = "";
	private String sfiRating = "0";
	private int detailStatusNt = 1;
	private int detailStatus = 0;
	private String avarageFlag = "";
	private String assessmentDescription = "";
	
	
	
	

	public String getAvarageFlag() {
		return avarageFlag;
	}

	public void setAvarageFlag(String avarageFlag) {
		this.avarageFlag = avarageFlag;
	}

	public String getAssessmentDescription() {
		return assessmentDescription;
	}

	public void setAssessmentDescription(String assessmentDescription) {
		this.assessmentDescription = assessmentDescription;
	}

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

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	public String getAssessmentId() {
		return assessmentId;
	}

	public void setAssessmentId(String assessmentId) {
		this.assessmentId = assessmentId;
	}

	public String getAssessFlag() {
		return assessFlag;
	}

	public void setAssessFlag(String assessFlag) {
		this.assessFlag = assessFlag;
	}

	public String getSfiDescription() {
		return sfiDescription;
	}

	public void setSfiDescription(String sfiDescription) {
		this.sfiDescription = sfiDescription;
	}

	public String getSfiRating() {
		return sfiRating;
	}

	public void setSfiRating(String sfiRating) {
		this.sfiRating = sfiRating;
	}

	public int getDetailStatusNt() {
		return detailStatusNt;
	}

	public void setDetailStatusNt(int detailStatusNt) {
		this.detailStatusNt = detailStatusNt;
	}

	public int getDetailStatus() {
		return detailStatus;
	}

	public void setDetailStatus(int detailStatus) {
		this.detailStatus = detailStatus;
	}

}
