package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum AssignedRecommendationsEnum {

	DRUG("Drug Information"),
	PHARMACOGENOMIC("Pharmacogenomic Recommendation"),
	EFFECT("Biological Effect of Biomarker"),
	BIOMARKER("Biomarker Description");

	private final String value;

	AssignedRecommendationsEnum(String value) {
		this.value = value;
	}

	public static AssignedRecommendationsEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return AssignedRecommendationsEnum
				.valueOf(AssignedRecommendationsEnum.class, name);
	}

	public static AssignedRecommendationsEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (AssignedRecommendationsEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (AssignedRecommendationsEnum v : values()) {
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
