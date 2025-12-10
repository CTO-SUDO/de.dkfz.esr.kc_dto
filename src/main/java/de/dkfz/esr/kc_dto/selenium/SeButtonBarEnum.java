package de.dkfz.esr.kc_dto.selenium;



public enum SeButtonBarEnum implements SeleniumEnum {

	COMMENTS("se_buttonBar_comments"),
	GENETIC_BIOMARKERS("se_buttonBar_geneticBiomarkers"),
	INTEGRATED_BIOMARKERS("se_buttonBar_integratedBiomarkers"),
	CLINICAL_BIOMARKERS("se_buttonBar_clinicalBiomarkers"),
	PRESENTATION("se_buttonBar_presentation"),
	RECOMMENDATIONS("se_buttonBar_recommendations");

	private final String value;

	SeButtonBarEnum(String value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return this.value;
	}
}
