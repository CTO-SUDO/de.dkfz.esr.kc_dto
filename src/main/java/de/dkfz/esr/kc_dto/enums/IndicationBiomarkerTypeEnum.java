package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum IndicationBiomarkerTypeEnum {

	VARIANT("Variant"),
	COMPLEXE_BIOMARKER("Complexe biomarker"),
	CUSTOM("Custom");

	private final String value;

	IndicationBiomarkerTypeEnum(String value) {
		this.value = value;
	}

	public static IndicationBiomarkerTypeEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return IndicationBiomarkerTypeEnum
				.valueOf(IndicationBiomarkerTypeEnum.class, name);
	}

	public static IndicationBiomarkerTypeEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (IndicationBiomarkerTypeEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (IndicationBiomarkerTypeEnum v : values()) {
			list.add(v.toString());
		}
		return list;
	}

	@Override
	public String toString() {
		return this.value;
	}

	public String getName() {
		return this.name();
	}
}
