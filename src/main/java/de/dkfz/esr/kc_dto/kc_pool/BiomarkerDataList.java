package de.dkfz.esr.kc_dto.kc_pool;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 - 2024 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class BiomarkerDataList extends
		GsonClass {

	private List<BiomarkerData> biomarker_data;
	private String apiKey;

	public BiomarkerDataList() {
	}

	public BiomarkerDataList(List<BiomarkerData> biomarker_data, String apiKey) {
		this.biomarker_data = biomarker_data;
		this.apiKey = apiKey;
	}

	public String getApiKey() {
		return apiKey;
	}

	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}

	public List<BiomarkerData> getBiomarker_data() {
		return biomarker_data;
	}

	public void setBiomarker_data(List<BiomarkerData> biomarker_data) {
		this.biomarker_data = biomarker_data;
	}
}
