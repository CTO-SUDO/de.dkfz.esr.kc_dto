package de.dkfz.esr.kc_dto.kc_pool;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 - 2023 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import de.dkfz.esr.json_library.GsonClass;

import java.util.Objects;

public class Integer_Range extends GsonClass implements Cloneable {

	private Integer start;
	private Integer end;

	public Integer_Range(Integer start, Integer end) {
		this.start = start;
		this.end = end;
	}

	public Integer getStart() {
		return start;
	}

	public void setStart(Integer start) {
		this.start = start;
	}

	public Integer getEnd() {
		return end;
	}

	public void setEnd(Integer end) {
		this.end = end;
	}

	public Integer_Range() {
		this.start = 0;
		this.end = 0;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(start, end
				);
	}

	public int getLength() {
		return getEnd() - getStart();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			Integer_Range s = (Integer_Range) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public Integer_Range clone() {
		try {
			return (Integer_Range) super.clone();
		} catch (CloneNotSupportedException e) {
			throw new AssertionError();
		}
	}
}
