package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum EvidenceBaseSourceTypeEnum {

	DRUG_ID("Drug Information ID"),
	BEA_ID("Biological Effect of Alteration Information ID"),
	PATHWAY_ID("Pathway Information ID"),
	DESCRIPTION_ID("Biomarker Description ID"),
	PHARMACOGENOMIC_ID("Pgarmacogenomic Recommendation ID"),
	UNKNOWN("Unknown");

	private final String value;

	EvidenceBaseSourceTypeEnum(String value) {
		this.value = value;
	}

	public static EvidenceBaseSourceTypeEnum getEnumByName(String name) {
		try {
			return EvidenceBaseSourceTypeEnum
					.valueOf(EvidenceBaseSourceTypeEnum.class, name);
		} catch (Exception e) {
			return EvidenceBaseSourceTypeEnum.UNKNOWN;
		}
	}

	public static EvidenceBaseSourceTypeEnum getEnumByValue(String value) {
		try {
			if (value == null) {
				throw new NullPointerException();
			}
			for (EvidenceBaseSourceTypeEnum v : values()) {
				if (v.value.equalsIgnoreCase(value)) {
					return v;
				}
			}
			return EvidenceBaseSourceTypeEnum.UNKNOWN;
		} catch (Exception e) {
			return EvidenceBaseSourceTypeEnum.UNKNOWN;
		}
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (EvidenceBaseSourceTypeEnum v : values()) {
			list.add(v.toString());
		}
		list.sort(null);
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
