package de.dkfz.esr.kc_dto.enums;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum BiomarkerMessageTypeEnum {

	INFO("Info"),
	WARNING("Warning"),
	ALERT("Alert");

	private final String value;

	BiomarkerMessageTypeEnum(String value) {
		this.value = value;
	}

	public static BiomarkerMessageTypeEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return BiomarkerMessageTypeEnum
				.valueOf(BiomarkerMessageTypeEnum.class, name);
	}

	public static BiomarkerMessageTypeEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (BiomarkerMessageTypeEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (BiomarkerMessageTypeEnum v : values()) {
			list.add(v.toString());
		}
		return list;
	}

	public static List<BiomarkerMessageTypeEnum> getValues() {
		return Arrays.stream(values()).collect(Collectors.toList());
	}

	@Override
	public String toString() {
		return this.value;
	}

	public String getName() {
		return this.name();
	}
}
