package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum SummaryRecommendationBaseEnum {
	Empty(""),
	WGS("Whole-Genome-Sequenzierung"),
	WES("Whole-Exome-Sequenzierung"),
	TS("Transkiptom-Sequenzierung"),
	WGTS("Whole-Genome- und Transkriptom-Sequenzierung"),
	WETS("Whole-Exom- und Transkriptom-Sequenzierung");

	private final String value;

	SummaryRecommendationBaseEnum(String value) {
		this.value = value;
	}

	public static SummaryRecommendationBaseEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return SummaryRecommendationBaseEnum
				.valueOf(SummaryRecommendationBaseEnum.class, name);
	}

	public static SummaryRecommendationBaseEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (SummaryRecommendationBaseEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (SummaryRecommendationBaseEnum v : values()) {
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
