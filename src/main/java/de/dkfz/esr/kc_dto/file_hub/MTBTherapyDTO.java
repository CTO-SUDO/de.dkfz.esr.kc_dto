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

public class MTBTherapyDTO  extends GsonClass implements Serializable {
private String therapy;
	private String best_response;
	private String date;

	public MTBTherapyDTO() {
	}

	public MTBTherapyDTO(String therapy, String best_response, String date) {
		this.therapy = therapy;
		this.best_response = best_response;
		this.date = date;
	}

	public String getTherapy() {
		return therapy;
	}

	public void setTherapy(String therapy) {
		this.therapy = therapy;
	}

	public String getBest_response() {
		return best_response;
	}

	public void setBest_response(String best_response) {
		this.best_response = best_response;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}
}
