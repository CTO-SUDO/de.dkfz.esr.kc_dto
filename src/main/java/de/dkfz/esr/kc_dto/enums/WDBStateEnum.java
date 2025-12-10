package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum WDBStateEnum {

	PENDING("Pending"),
	REJECTED("Rejected"),
	DELETED("Deleted"),
	EXTERNAL("External BoCK"),
	EDITING("Editing"),
	ACCEPTED("Approved");

	private final String value;

	WDBStateEnum(String value) {
		this.value = value;
	}

	public static WDBStateEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return WDBStateEnum
				.valueOf(WDBStateEnum.class, name);
	}

	public static WDBStateEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (WDBStateEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (WDBStateEnum v : values()) {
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

