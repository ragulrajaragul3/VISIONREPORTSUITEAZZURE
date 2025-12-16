package com.vision.vb;

import java.util.List;

public class AmlCflHeadersVb extends CommonVb {

	public String country;
	public String leBook;
	private String referenceId = "";
	private String reportingSfiName = "";
	private String referencePeriodFromDate = "";
	private String referencePeriodToDate = "";
	private String submissionDate = "";
	private String makerName = "";
	private String makerDepartment = "";
	private String makerTitle = "";
	private String makerEmail = "";
	private String makerPhone = "";
	private String makerDesignation = "";
	private String verifierName = "";
	private String verifierTitle = "";
	private String verifierEmail = "";
	private String verifierDesignation = "";
	private String bouContactNumber = "";
	private String bouName = "";
	private String bouTitle = "";
	private String bouPhone = "";
	private String bouEmail = "";
	private String bouDesignation = "";
	private int headerStatusNt = 1;
	private int headerStatus = 0;
	private String categoryId = "";
	private String assessmentId = "";
	public String targetCountry = "";
	public String targetLeBook = "";
	private String targetReferenceId = "";
	private String targetReportingSfiName = "";
	List<SmartSearchVb> smartSearchOpt = null;
	List<AmlCflDetailsVb> almCflDetailsList = null;
	List<AmlCflCategoriesVb> amlCflCategoriesList = null; 
	List<AmlCflQuestionairesVb> amlCflQuestionairesList = null;
	
	
	
	
	public String getMakerDesignation() {
		return makerDesignation;
	}
	public void setMakerDesignation(String makerDesignation) {
		this.makerDesignation = makerDesignation;
	}
	public String getVerifierDesignation() {
		return verifierDesignation;
	}
	public void setVerifierDesignation(String verifierDesignation) {
		this.verifierDesignation = verifierDesignation;
	}
	public String getBouDesignation() {
		return bouDesignation;
	}
	public void setBouDesignation(String bouDesignation) {
		this.bouDesignation = bouDesignation;
	}
	public String getTargetCountry() {
		return targetCountry;
	}
	public void setTargetCountry(String targetCountry) {
		this.targetCountry = targetCountry;
	}
	public String getTargetLeBook() {
		return targetLeBook;
	}
	public void setTargetLeBook(String targetLeBook) {
		this.targetLeBook = targetLeBook;
	}
	public String getTargetReferenceId() {
		return targetReferenceId;
	}
	public void setTargetReferenceId(String targetReferenceId) {
		this.targetReferenceId = targetReferenceId;
	}
	public String getTargetReportingSfiName() {
		return targetReportingSfiName;
	}
	public void setTargetReportingSfiName(String targetReportingSfiName) {
		this.targetReportingSfiName = targetReportingSfiName;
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
	public String getReportingSfiName() {
		return reportingSfiName;
	}
	public void setReportingSfiName(String reportingSfiName) {
		this.reportingSfiName = reportingSfiName;
	}
	public String getReferencePeriodFromDate() {
		return referencePeriodFromDate;
	}
	public void setReferencePeriodFromDate(String referencePeriodFromDate) {
		this.referencePeriodFromDate = referencePeriodFromDate;
	}
	public String getReferencePeriodToDate() {
		return referencePeriodToDate;
	}
	public void setReferencePeriodToDate(String referencePeriodToDate) {
		this.referencePeriodToDate = referencePeriodToDate;
	}
	public String getSubmissionDate() {
		return submissionDate;
	}
	public void setSubmissionDate(String submissionDate) {
		this.submissionDate = submissionDate;
	}
	public String getMakerName() {
		return makerName;
	}
	public void setMakerName(String makerName) {
		this.makerName = makerName;
	}
	public String getMakerDepartment() {
		return makerDepartment;
	}
	public void setMakerDepartment(String makerDepartment) {
		this.makerDepartment = makerDepartment;
	}
	public String getMakerTitle() {
		return makerTitle;
	}
	public void setMakerTitle(String makerTitle) {
		this.makerTitle = makerTitle;
	}
	public String getMakerEmail() {
		return makerEmail;
	}
	public void setMakerEmail(String makerEmail) {
		this.makerEmail = makerEmail;
	}
	public String getMakerPhone() {
		return makerPhone;
	}
	public void setMakerPhone(String makerPhone) {
		this.makerPhone = makerPhone;
	}
	public String getVerifierName() {
		return verifierName;
	}
	public void setVerifierName(String verifierName) {
		this.verifierName = verifierName;
	}
	public String getVerifierTitle() {
		return verifierTitle;
	}
	public void setVerifierTitle(String verifierTitle) {
		this.verifierTitle = verifierTitle;
	}
	public String getVerifierEmail() {
		return verifierEmail;
	}
	public void setVerifierEmail(String verifierEmail) {
		this.verifierEmail = verifierEmail;
	}
	public String getBouContactNumber() {
		return bouContactNumber;
	}
	public void setBouContactNumber(String bouContactNumber) {
		this.bouContactNumber = bouContactNumber;
	}
	public String getBouName() {
		return bouName;
	}
	public void setBouName(String bouName) {
		this.bouName = bouName;
	}
	public String getBouTitle() {
		return bouTitle;
	}
	public void setBouTitle(String bouTitle) {
		this.bouTitle = bouTitle;
	}
	public String getBouPhone() {
		return bouPhone;
	}
	public void setBouPhone(String bouPhone) {
		this.bouPhone = bouPhone;
	}
	public String getBouEmail() {
		return bouEmail;
	}
	public void setBouEmail(String bouEmail) {
		this.bouEmail = bouEmail;
	}
	public int getHeaderStatusNt() {
		return headerStatusNt;
	}
	public void setHeaderStatusNt(int headerStatusNt) {
		this.headerStatusNt = headerStatusNt;
	}
	public int getHeaderStatus() {
		return headerStatus;
	}
	public void setHeaderStatus(int headerStatus) {
		this.headerStatus = headerStatus;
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
	public List<SmartSearchVb> getSmartSearchOpt() {
		return smartSearchOpt;
	}
	public void setSmartSearchOpt(List<SmartSearchVb> smartSearchOpt) {
		this.smartSearchOpt = smartSearchOpt;
	}
	public List<AmlCflDetailsVb> getAlmCflDetailsList() {
		return almCflDetailsList;
	}
	public void setAlmCflDetailsList(List<AmlCflDetailsVb> almCflDetailsList) {
		this.almCflDetailsList = almCflDetailsList;
	}
	public List<AmlCflCategoriesVb> getAmlCflCategoriesList() {
		return amlCflCategoriesList;
	}
	public void setAmlCflCategoriesList(List<AmlCflCategoriesVb> amlCflCategoriesList) {
		this.amlCflCategoriesList = amlCflCategoriesList;
	}
	public List<AmlCflQuestionairesVb> getAmlCflQuestionairesList() {
		return amlCflQuestionairesList;
	}
	public void setAmlCflQuestionairesList(List<AmlCflQuestionairesVb> amlCflQuestionairesList) {
		this.amlCflQuestionairesList = amlCflQuestionairesList;
	}
	
		
	

}
