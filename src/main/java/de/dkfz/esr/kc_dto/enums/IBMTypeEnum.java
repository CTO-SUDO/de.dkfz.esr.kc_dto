package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum IBMTypeEnum {

	TMB("TMB"),
	ENTITY("Entity"),
	QUALITY("Quality"),
	HRD_LST_TAI("HRD / LST / TAI"),
	HRD("HRD"),
	LST("LST"),
	TAI("TAI"),
	MSI("MSIsensor"),
	TOPART("TopArt"),
	TUBO("TuBoSlides"),
	MUT_SIGNATURES("Signatures"),
	PURITY("Purity"),
	PLOIDY("Ploidy"),
	BASKET("Basket"),
	CNV("CNV"),
	INFO("Additional Information"),
	METHYLATION_SCORE("Methylation Score"),
	ALTSCORE("ALT-Score / Telomere Content Ratio (log2)"),
	MUT_SIGNATURE("Signature");

	private final String value;

	IBMTypeEnum(String value) {
		this.value = value;
	}

	public static IBMTypeEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return IBMTypeEnum
				.valueOf(IBMTypeEnum.class, name);
	}

	public static IBMTypeEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (IBMTypeEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (IBMTypeEnum v : values()) {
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
