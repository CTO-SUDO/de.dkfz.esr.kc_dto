package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum BiomarkerDataTypeEnum {

	MBM("Molecular biomarker"),
	IBM("Integrated biomarker"),
	OBM("Other biomarker"),
	PGBM("Pharmacogenomic biomarker"),
	FREE("Free text biomarker");

	private final String value;

	BiomarkerDataTypeEnum(String value) {
		this.value = value;
	}

	public static BiomarkerDataTypeEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return BiomarkerDataTypeEnum
				.valueOf(BiomarkerDataTypeEnum.class, name);
	}

	public static BiomarkerDataTypeEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (BiomarkerDataTypeEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (BiomarkerDataTypeEnum v : values()) {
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
