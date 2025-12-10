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
import de.dkfz.esr.kc_dto.enums.BiomarkerDataTypeEnum;

public class TagType extends GsonClass {

	private String biomarker_tag;
	private BiomarkerDataTypeEnum biomarker_type;

	public TagType() {
	}

	public TagType(String biomarker_tag, BiomarkerDataTypeEnum biomarker_type) {
		this.biomarker_tag = biomarker_tag;
		this.biomarker_type = biomarker_type;
	}

	public String getBiomarker_tag() {
		return biomarker_tag;
	}

	public void setBiomarker_tag(String biomarker_tag) {
		this.biomarker_tag = biomarker_tag;
	}

	public BiomarkerDataTypeEnum getBiomarker_type() {
		return biomarker_type;
	}

	public void setBiomarker_type(BiomarkerDataTypeEnum biomarker_type) {
		this.biomarker_type = biomarker_type;
	}
}
