package de.dkfz.esr.kc_dto.file_hub;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 - 2025 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 * 
 * For more Details see LICENSE.txt
 * #L%
 */

import de.dkfz.esr.json_library.GsonClass;
import java.io.Serializable;

public class GermlineDTO extends GsonClass implements Serializable {
	private String gene;
	private String sample;
	private String comment;

	public GermlineDTO() {
	}

	public GermlineDTO(String gene, String sample, String comment) {
		this.gene = gene;
		this.sample = sample;
		this.comment = comment;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}
