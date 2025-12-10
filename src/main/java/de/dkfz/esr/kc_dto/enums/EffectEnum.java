package de.dkfz.esr.kc_dto.enums;




/**
 * Created on 13.10.2020.
 */

public enum EffectEnum {

	GAIN_OF_FUNCTION("Gain-of-function"),
	SWITCH_OF_FUNCTION("Switch-of-function"),
	LOSS_OF_FUNCTION("Loss-of-function"),
	NEUTRAL("Neutral"),
	LIKELY_GAIN_OF_FUNCTION("Likely Gain-of-function"),
	LIKELY_SWITCH_OF_FUNCTION("Likely Switch-of-function"),
	LIKELY_LOSS_OF_FUNCTION("Likely Loss-of-function"),
	LIKELY_NEUTRAL("Likely Neutral"),
	INCONCLUSIVE("Inconclusive"),
	NULL("Null"),

	UNCERTAIN_SIGNIFICANCE("Uncertain significance"),
	ONCOGENIC_PATHOGENIC("Oncogenic / pathogenic"),
	LIKELY_ONCOGENIC_PATHOGENIC("Likely oncogenic / pathogenic"),
	BENIGN("Benign"),
	LIKELY_BENIGN("Likely benign");

	private static final EffectEnum[] effectEnums = EffectEnum.values();
	/**
	 * This value contains a description of the enum in user readable text.
	 */
	private final String value;

	/**
	 * Constructor
	 *
	 * @param value Value for a specific Enum
	 */
	EffectEnum(String value) {
		this.value = value;
	}

	/**
	 * This method returns a specific enum by its defined name {@code name}.
	 * <p>
	 * (For example, the name {@code name} string "CANCELED"  will return the
	 * TransmissionStatusEnum.CANCELED)
	 *
	 * @param name The string representation of the enum
	 * @return The enum constant if the string match an enum name
	 * @throws IllegalArgumentException if there is no specific enum matching the entered String
	 * @throws NullPointerException     if {@code name} is null
	 */
	public static EffectEnum getEnumByName(String name)
			throws IllegalArgumentException, NullPointerException {
		return EffectEnum
				.valueOf(EffectEnum.class, name);
	}

	/**
	 * This method returns a specific enum by its defined value {@code value}. The enum is only
	 * returned if the value {@code value} string and the value of an enum match exactly.
	 * <p>
	 * (For example, "Der Upload wurde manuel abgebrochen." is the name of the
	 * TransmissionStatusEnum.CANCELED)
	 *
	 * @param value The string representation of the value of an enum.
	 * @return The enum constant if the string match the exact value of an enum.
	 * @throws IllegalArgumentException if there is no specific enum matching the entered String
	 * @throws NullPointerException     if {@code name} is null
	 */
	public static EffectEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (EffectEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static EffectEnum[] getEffectMutation() {
		EffectEnum[] mutEffectEnums = new EffectEnum[10];

		for (int i = 0; i < mutEffectEnums.length; i++) {
			mutEffectEnums[i] = effectEnums[i];
		}
		return mutEffectEnums;
	}

	public static EffectEnum[] getEffectOncogenicity() {
		EffectEnum[] oncoEffectEnums = new EffectEnum[5];

		oncoEffectEnums[0] = effectEnums[10];
		oncoEffectEnums[1] = effectEnums[11];
		oncoEffectEnums[2] = effectEnums[12];
		oncoEffectEnums[3] = effectEnums[13];
		oncoEffectEnums[4] = effectEnums[14];

		return oncoEffectEnums;
	}

	public static EffectEnum getEnumByValueMapping(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		if (value.equalsIgnoreCase("Inconclusive")) {
			return UNCERTAIN_SIGNIFICANCE;
		} else if (value.equalsIgnoreCase("Oncogenic")) {
			return ONCOGENIC_PATHOGENIC;
		} else if (value.equalsIgnoreCase("Likely Oncogenic")) {
			return LIKELY_ONCOGENIC_PATHOGENIC;
		} else if (value.equalsIgnoreCase("Neutral")) {
			return BENIGN;
		} else if (value.equalsIgnoreCase("Likely Neutral")) {
			return LIKELY_BENIGN;
		} else {
			for (EffectEnum v : values()) {
				if (v.value.equalsIgnoreCase(value)) {
					return v;
				}
			}
		}

		throw new IllegalArgumentException();
	}

	/**
	 * Return the value of an enum as a string. This is a user friendly and readable interpretation of
	 * the enum. Don't use this to store the enum, for example in a database, instead of this you
	 * should use getName() {@link #getName} in such a case.
	 *
	 * @return value of this enum as a string
	 */
	@Override
	public String toString() {
		return this.value;
	}

	/**
	 * Return the name of this enum as a string. This could be used for database entries of the
	 * TransmissionStatusEnum.
	 * <p>
	 * For user information, you should always prefer the toString() {@link #toString} method, which
	 * implements a more readable representation of this enum.
	 *
	 * @return the name of this enum
	 */
	public String getName() {
		return this.name();
	}

}
