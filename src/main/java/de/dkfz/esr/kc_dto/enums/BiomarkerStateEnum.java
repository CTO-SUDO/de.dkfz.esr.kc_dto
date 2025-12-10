package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum BiomarkerStateEnum {

	NEW("New"),
	EDITED("Edited"),
	SELECTED("Selection changed"),
	VALIDATED("Validation changed"),
	OUTDATED("Outdated"),
	RESTORED("Restored"),
	BACKUPED("Backuped");

	private final String value;

	BiomarkerStateEnum(String value) {
		this.value = value;
	}

	public static BiomarkerStateEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return BiomarkerStateEnum
				.valueOf(BiomarkerStateEnum.class, name);
	}

	public static BiomarkerStateEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (BiomarkerStateEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (BiomarkerStateEnum v : values()) {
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
