package de.dkfz.esr.kc_dto.enums;

/*-
 * #%L
 * Mateo DB
 * %%
 * Copyright (C) 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import java.util.ArrayList;
import java.util.List;

public enum RightEnum {

	READ_PENDING("ReadPending"),
	READ_APPROVED("ReadApproved"),
	READ_DELETED("ReadDeleted"),
	READ_EXTERNAL("ReadExternal"),
	READ_REJECTED("ReadRejected"),
	EDIT_OWN_PENDING("EditOwnPending"),
	EDIT_EDITING("EditEditing"),
	EDIT_PENDING("EditPending"),
	CREATE_ENTRIES("CreateEntries"),
	READ_HISTORY("ReadHistory"),
	READ_METADATA("ReadMetaData"),
	COMMENTS("Comments"),
	SET_APPROVED("SetApproved"),
	SET_EDITING("SetEditing"),
	SET_REJECTED("SetRejected"),
	SET_DELETED("SetDeleted");

	private final String value;

	RightEnum(String value) {
		this.value = value;
	}

	public static RightEnum getEnumByValue(String value)
			throws IllegalArgumentException, NullPointerException {
		if (value == null) {
			throw new NullPointerException();
		}
		for (RightEnum v : values()) {
			if (v.value.equalsIgnoreCase(value)) {
				return v;
			}
		}
		throw new IllegalArgumentException();
	}

	public static List<String> getStringValues() {
		List<String> list = new ArrayList<>();
		for (RightEnum v : values()) {
			list.add(v.toString());
		}
		return list;
	}

	@Override
	public String toString() {
		return this.value;
	}
}
