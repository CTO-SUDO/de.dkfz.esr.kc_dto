package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum IBMEntryTypeEnum {
	ENTITY("Entity"),
	QUALITY("Quality"),
	HRD("HRD"),
	LST("LST"),
	TAI("TAI"),
	MSI("MSIsensor"),
	PLOIDY("Ploidy"),
	PURITY("Purity"),
	ALTSCORE("ALT-Score"),
	TMB("TMB"),
	TMBHIGH("TMB High"),
	TELOMERECONTENT("Telomere Content Ratio (log2)"),
	MUT_SIG("Signature"),
	MUT_SIG_FULL("Signature"),
	CONFIDENCE_START("Confidence Intervall Start"),
	CONFIDENCE_END("Confidence Intervall End"),
	SAMPLES("Samples"),
	SEQUENCING("Sequencing"),
	MUT_SIGS("Signatures"),
	MUT_SIGS_SCORE("Signatures Points"),
	SOMATIC("Somatic Alterations"),
	SOMATIC_SCORE("Somatic Alterations Points"),
	GERMLINE("Germline Alterations"),
	GERMLINE_SCORE("Germline Alterations Points"),
	CELLCYCLE("Cell Cycle"),
	RAS("RAF-MEK-ERK"),
	RTK("Tyrosine Kinase"),
	DEVELOP("Developmental Pathways"),
	OTHER("Other"),
	MTOR("PI3K-AKT-mTOR"),
	DNAREPAIR("DNA Damage Response"),
	SNVS("SNVs"),
	INDELS("InDels"),
	HRD_LST_SCORE("HRD-LST Points"),
	INFO("Additional Information"),
	METHYLATION_PREDICTION("Methylation Prediction"),
	METHYLATION_PIPELINE("Methylation Pipeline"),
	METHYLATION_VERSION("Methylation Pipeline Version"),
	IMMUNOTHHERAPY("Immunotherapy");

	private final String value;

	IBMEntryTypeEnum(String value) {
		this.value = value;
	}

	public static IBMEntryTypeEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return IBMEntryTypeEnum
				.valueOf(IBMEntryTypeEnum.class, name);
	}

	public static IBMEntryTypeEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (IBMEntryTypeEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (IBMEntryTypeEnum v : values()) {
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
