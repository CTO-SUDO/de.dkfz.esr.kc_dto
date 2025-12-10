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

import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

public class PharmacogenomicRecommendation extends GsonClass implements
		Comparable<PharmacogenomicRecommendation>, Cloneable {

	private String drug;
	private String recommendation;
	private String knowledgebase;

	public PharmacogenomicRecommendation(String drug, String recommendation, String knowledgebase) {
		this.drug = drug;
		this.recommendation = recommendation;
		this.knowledgebase = knowledgebase;
	}

	public String getKnowledgebase() {
		return knowledgebase;
	}

	public PharmacogenomicRecommendation() {
	}

	public void setKnowledgebase(String knowledgebase) {
		this.knowledgebase = knowledgebase;
	}

	public String getDrugName() {
		return drug != null ? drug : "";
	}

	public String getDrug() {
		return drug;
	}

	public void setDrug(String drug) {
		this.drug = drug;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}

	@Override
	public PharmacogenomicRecommendation clone() throws CloneNotSupportedException {
		return (PharmacogenomicRecommendation) super.clone();
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(knowledgebase, drug, recommendation
				);
	}

	@Override
	public int compareTo(PharmacogenomicRecommendation o) {
		return getDrug().compareTo(o.getDrug());
	}
}
