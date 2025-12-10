package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum GeneSummaryTypeEnum {

	GENES_WITH_HITS("Genes from Baskets"),
	FULL("All Genetic Biomarker"),
	LIMITED("Genetic Biomarker"),
	GOI("Genes of Interest (GOI)"),
	GOI_EXPRESSION("GOIs for Expressions"),
	EXPRESSION_TARGETS("Expression Targets (MASTER)"),
	GOI_DRUGGABLE("Genes from Druggable Lesions"),
	ACTIONABLE("Actionable Genes from OncoKB"),
	COSMIC("Cancer Gene Census from COSMIC"),
	CANCER_GENE_CENSUS("GOI Cancer Gene Census");

	private final String value;

	GeneSummaryTypeEnum(String value) {
		this.value = value;
	}

	public static GeneSummaryTypeEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return GeneSummaryTypeEnum
				.valueOf(GeneSummaryTypeEnum.class, name);
	}

	public static GeneSummaryTypeEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (GeneSummaryTypeEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (GeneSummaryTypeEnum v : values()) {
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
