package de.dkfz.esr.kc_dto.biomarker;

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

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class BiomarkerDiscussion extends GsonClass implements Comparable<BiomarkerDiscussion>,
		Cloneable {

	private UUID comment_id;
	private UUID bioamrker_id;
	private String entry;
	private String entry_user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public BiomarkerDiscussion() {
	}

	public BiomarkerDiscussion(UUID comment_id, UUID bioamrker_id, String entry, String entry_user,
			LocalDateTime entry_date) {
		this.comment_id = comment_id;
		this.bioamrker_id = bioamrker_id;
		this.entry = entry;
		this.entry_user = entry_user;
		this.entry_date = entry_date;
	}

	public UUID getComment_id() {
		return comment_id;
	}

	public void setComment_id(UUID comment_id) {
		this.comment_id = comment_id;
	}

	public UUID getBioamrker_id() {
		return bioamrker_id;
	}

	public void setBioamrker_id(UUID bioamrker_id) {
		this.bioamrker_id = bioamrker_id;
	}

	public String getEntry() {
		return entry;
	}

	public void setEntry(String entry) {
		this.entry = entry;
	}

	public String getEntry_user() {
		return entry_user;
	}

	public void setEntry_user(String entry_user) {
		this.entry_user = entry_user;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(comment_id, bioamrker_id, entry, entry_user,
						entry_date);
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
			BiomarkerDiscussion s = (BiomarkerDiscussion) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public int compareTo(BiomarkerDiscussion other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.getEntry_date().compareTo(other.getEntry_date());
	}

	@Override
	protected BiomarkerDiscussion clone() throws CloneNotSupportedException {
		return (BiomarkerDiscussion) super.clone();
	}
}
