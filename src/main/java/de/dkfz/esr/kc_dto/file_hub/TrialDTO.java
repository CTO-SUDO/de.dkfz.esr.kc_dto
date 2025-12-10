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

public class TrialDTO extends GsonClass implements Serializable {
	private String trial;
	private String registry_id;
	private String description;

	public TrialDTO() {
	}

	public TrialDTO(String trial, String registry_id, String description) {
		this.trial = trial;
		this.registry_id = registry_id;
		this.description = description;
	}

	public String getTrial() {
		return trial;
	}

	public void setTrial(String trial) {
		this.trial = trial;
	}

	public String getRegistry_id() {
		return registry_id;
	}

	public void setRegistry_id(String registry_id) {
		this.registry_id = registry_id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
