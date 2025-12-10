package de.dkfz.esr.kc_dto.enums;



public enum CumulatedEvidenceEnum {
	M1A("m1A",
			"In der gleichen Tumorentität wurde der prädiktive Wert des Biomarkers oder die klinische Wirksamkeit in einer BiomarkerData-stratifizierten Kohorte einer adäquat gepowerten prospektiven Studie oder Metaanalyse gezeigt. "),
	M1B("m1B",
			"In der gleichen Tumorentität wurde der prädiktive Wert des Biomarkers oder die klinische Wirksamkeit in einer retrospektiven Kohorte oder Fall-Kontroll-Studie gezeigt. "),
	M1C("m1C", "Ein oder mehrere Fallberichte in der gleichen Tumorentität. "),
	M2A("m2A",
			"In einer anderen Tumorentität wurde der prädiktive Wert des Biomarkers oder die klinische Wirksamkeit in einer BiomarkerData-stratifizierten Kohorte einer adäquat gepowerten prospektiven Studie oder Metaanalyse gezeigt."),
	M2B("m2B",
			"In einer anderen Tumorentität wurde der prädiktive Wert des Biomarkers oder die Klinische Wirksamkeit in einer retrospektiven Kohorte oder Fall-Kontroll-Studie gezeigt."),
	M2C("m2C",
			"Unabhängig von der Tumorentität wurde beim Vorliegen des Biomarkers eine klinische Wirksamkeit in einem oder mehreren Fallberichten gezeigt."),
	M3("m3",
			"Präklinische Daten (in-vitro-/in-vivo-Modelle, funktionelle Untersuchungen) zeigen eine Assoziation des Biomarkers mit der Wirksamkeit der Medikation, welche durch eine wissenschaftliche Rationale gestützt wird."),
	M4("m4",
			"Eine wissenschaftliche, biologische Rationale legt eine Assoziation des Biomarkers mit der Wirksamkeit der Medikation nahe, welche bisher nicht durch (prä)klinische Daten gestützt wird."),
	M1A_M1B("m1A-m1B", ""),
	M1A_M1C("m1A-m1C", ""),
	M1A_M2A("m1A-m2A", ""),
	M1A_M2B("m1A-m2B", ""),
	M1A_M2C("m1A-m2C", ""),
	M1A_M3("m1A-m3", ""),
	M1A_M4("m1A-m4", ""),
	M1B_M1C("m1B-m1C", ""),
	M1B_M2A("m1B-m2A", ""),
	M1B_M2B("m1B-m2B", ""),
	M1B_M2C("m1B-m2C", ""),
	M1B_M3("m1B-m3", ""),
	M1B_M4("m1B-m4", ""),
	M1C_M2A("m1C-m2A", ""),
	M1C_M2B("m1C-m2B", ""),
	M1C_M2C("m1C-m2C", ""),
	M1C_M3("m1C-m3", ""),
	M1C_M4("m1C-m4", ""),
	M2A_M2B("m2A-m2B", ""),
	M2A_M2C("m2A-m2C", ""),
	M2A_M3("m2A-m3", ""),
	M2A_M4("m2A-m4", ""),
	M2B_M2C("m2B-m2C", ""),
	M2B_M3("m2B-m3", ""),
	M2B_M4("m2B-m4", ""),
	M2C_M3("m2C-m3", ""),
	M2C_M4("m2C-m4", ""),
	M3_M4("m3-m4", "");

	private final String code;
	private final String description;

	CumulatedEvidenceEnum(String code, String description) {
		this.code = code;
		this.description = description;
	}

	public String getCode() {
		return code;
	}

	public String getDescription() {
		return description;
	}

	@Override
	public String toString() {
		return code;
	}
}
