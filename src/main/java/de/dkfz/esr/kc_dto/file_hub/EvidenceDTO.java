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

public class EvidenceDTO extends GsonClass implements Serializable {
private String type;
	private String text;
	private String 	registry_id;
	private String trial;

	public String getRegistry_id() {
		return registry_id;
	}

	public void setRegistry_id(String registry_id) {
		this.registry_id = registry_id;
	}

	public String getTrial() {
		return trial;
	}

	public void setTrial(String trial) {
		this.trial = trial;
	}

	public EvidenceDTO(String type, String text,String 	registry_id,String trial) {
		this.type = type;
		this.text = text;
		this.registry_id = registry_id;
		this.trial = trial;
	}

	public EvidenceDTO() {
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
}
