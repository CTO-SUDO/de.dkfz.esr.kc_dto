package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum ConspiciousFeatureEnum {
	VARIANT_TYPE("Variant type"),
	POSITION_PROTEIN("Position in protein"),
	RPKM_RANK("RPKMrank (of 149)"),
	FOLDCHANGE("Foldchange"),
	BREAKPOINT("Breakpoint"),
	READS("Reads"),
	TCN("Total copy number"),
	CNA("CNA Type"),
	VAF("Variant Allele Frequency"),
	ZSCORE("ZScore"),
	CHROM("Chromosome"),
	POS("Position"),
	SV("SV Type");

	private final String value;

	ConspiciousFeatureEnum(String value) {
		this.value = value;
	}

	public static ConspiciousFeatureEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return ConspiciousFeatureEnum
				.valueOf(ConspiciousFeatureEnum.class, name);
	}

	public static ConspiciousFeatureEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (ConspiciousFeatureEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (ConspiciousFeatureEnum v : values()) {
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
