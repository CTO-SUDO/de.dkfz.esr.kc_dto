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

public class Position extends GsonClass implements Comparable<Position>, Cloneable {

	private String chromosome;
	private Integer start_position;
	private Integer end_position;
	private String type;

	public Position(String chromosome, Integer start_position, Integer end_position, String type) {
		this.chromosome = chromosome;
		this.type = type;
		this.start_position = start_position;
		this.end_position = end_position;
	}

	public Position() {
	}

	public String getChromosome() {
		return chromosome;
	}

	public void setChromosome(String chromosome) {
		this.chromosome = chromosome;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getStart_position() {
		return start_position;
	}

	public void setStart_position(Integer start_position) {
		this.start_position = start_position;
	}

	public Integer getEnd_position() {
		return end_position;
	}

	public void setEnd_position(Integer end_position) {
		this.end_position = end_position;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(chromosome, start_position, end_position, type
				);
	}

	public String getFullPosition() {
		return getStart_position() != null && getStart_position().equals(getEnd_position()) ?
				getChromosome() + ":" + getStart_position() :
				getChromosome() + ":" + getStart_position() + "-" + getEnd_position();
	}

	public int getLength() {
		return getEnd_position() - getStart_position();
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
			Position s = (Position) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public int compareTo(Position o) {
		if (getFullPosition() == null || o.getFullPosition() == null) {
			return 0;
		}
		return o.getFullPosition().compareTo(getFullPosition());
	}

	@Override
	public Position clone() {
		try {
			return (Position) super.clone();
		} catch (CloneNotSupportedException e) {
			throw new AssertionError();
		}
	}
}
