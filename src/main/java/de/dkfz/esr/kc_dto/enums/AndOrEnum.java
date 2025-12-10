package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.List;

public enum AndOrEnum {

	AND("AND"),
	AND_NOT("AND_NOT"),
	OR("OR"),
	OR_NOT("OR_NOT");

	private final String value;

	AndOrEnum(String value) {
		this.value = value;
	}

	public static AndOrEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return AndOrEnum
				.valueOf(AndOrEnum.class, name);
	}

	public static AndOrEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (AndOrEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (AndOrEnum v : values()) {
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
