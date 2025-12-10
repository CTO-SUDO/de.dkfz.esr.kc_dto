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

public class MTBReportDataDTO  extends GsonClass implements Serializable {
private String template;
private String format;
private MTBReportMetaDataDTO data;

	public MTBReportDataDTO(String template, String format, MTBReportMetaDataDTO data) {
		this.template = template;
		this.format = format;
		this.data = data;
	}

	public MTBReportDataDTO() {
	}

	public String getTemplate() {
		return template;
	}

	public void setTemplate(String template) {
		this.template = template;
	}

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}

	public MTBReportMetaDataDTO getData() {
		return data;
	}

	public void setData(MTBReportMetaDataDTO data) {
		this.data = data;
	}
}
