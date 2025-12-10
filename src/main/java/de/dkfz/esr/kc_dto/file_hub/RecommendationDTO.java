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
import java.util.List;

public class RecommendationDTO extends GsonClass implements Serializable {
	private String name;
	private String ebase;
	private String freetext;
	private String priority;
	private List<EvidenceDTO> evidences;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEbase() {
		return ebase;
	}

	public void setEbase(String ebase) {
		this.ebase = ebase;
	}

	public String getFreetext() {
		return freetext;
	}

	public void setFreetext(String freetext) {
		this.freetext = freetext;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public List<EvidenceDTO> getEvidences() {
		return evidences;
	}

	public void setEvidences(List<EvidenceDTO> evidences) {
		this.evidences = evidences;
	}

	public RecommendationDTO() {
	}

	public RecommendationDTO(String name, String ebase, String freetext, String priority,
			List<EvidenceDTO> evidences) {
		this.name = name;
		this.ebase = ebase;
		this.freetext = freetext;
		this.priority = priority;
		this.evidences = evidences;
	}
}
