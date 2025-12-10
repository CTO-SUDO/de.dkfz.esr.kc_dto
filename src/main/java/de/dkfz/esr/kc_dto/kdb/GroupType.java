package de.dkfz.esr.kc_dto.kdb;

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

public class GroupType extends GsonClass {

	private String biomarker_group;
	private String biomarker_type;

	public GroupType() {
	}

	public GroupType(String biomarker_group, String biomarker_type) {
		this.biomarker_group = biomarker_group;
		this.biomarker_type = biomarker_type;
	}

	public String getBiomarker_group() {
		return biomarker_group;
	}

	public void setBiomarker_group(String biomarker_group) {
		this.biomarker_group = biomarker_group;
	}

	public String getBiomarker_type() {
		return biomarker_type;
	}

	public void setBiomarker_type(String biomarker_type) {
		this.biomarker_type = biomarker_type;
	}
}
