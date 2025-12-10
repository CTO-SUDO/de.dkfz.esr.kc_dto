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
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Float_Range extends GsonClass implements Cloneable {

	private BigDecimal start;
	private BigDecimal end;

	public Float_Range(BigDecimal start, BigDecimal end) {
		this.start = start.setScale(2, RoundingMode.DOWN);
		this.end = end.setScale(2, RoundingMode.UP);
	}

	public Float_Range() {
		setStart(BigDecimal.ZERO);
		setEnd(BigDecimal.ZERO);
	}

	public BigDecimal getStart() {
		return start;
	}

	public void setStart(BigDecimal start) {
		this.start = start;
	}

	public BigDecimal getEnd() {
		return end;
	}

	public void setEnd(BigDecimal end) {
		this.end = end;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(getStart(), getEnd()
				);
	}

	public BigDecimal getLength() {
		return getEnd().subtract(getStart());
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
			Float_Range other = (Float_Range) o;
			boolean start_equal = BigDecimal.ZERO.compareTo(getStart().subtract(other.getStart())) == 0;
			boolean end_equal = BigDecimal.ZERO.compareTo(getEnd().subtract(other.getEnd())) == 0;

			return start_equal && end_equal;
		}
		return false;
	}

	@Override
	public Float_Range clone() {
		try {
			Float_Range clone = (Float_Range) super.clone();
			clone.setStart(getStart());
			clone.setEnd(getEnd());
			return clone;
		} catch (CloneNotSupportedException e) {
			throw new AssertionError();
		}
	}
}
