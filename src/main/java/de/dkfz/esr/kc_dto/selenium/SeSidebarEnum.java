package de.dkfz.esr.kc_dto.selenium;



public enum SeSidebarEnum implements SeleniumEnum {
	PID_INPUT("se_patient_input"),
	PID_OUTPUT("se_patient_output");

	private final String value;

	SeSidebarEnum(String value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return this.value;
	}
}
