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

import java.io.Serializable;
import java.util.UUID;

public interface IBiomarkerType extends Serializable {

	UUID getId();

	void setId(UUID id);

	String getPid();

	public void setPid(String pid);

	String getSample();

	void setSample(String sample);

	String getName();
}
