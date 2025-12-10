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

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Pharmacogenomic extends GsonClass {

	private UUID id;
	private String pid;
	private String sample;
	private String gene;
	private String harmonized_genotype;
	private String harmonized_phenotype;
	private String pharmacogenomic_sample;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public Pharmacogenomic() {
	}

	public Pharmacogenomic(UUID id, String pid, String sample, String gene,
			String harmonized_genotype,
			String harmonized_phenotype, String pharmacogenomic_sample, LocalDateTime documentation_date,
			LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.gene = gene;
		this.harmonized_genotype = harmonized_genotype;
		this.harmonized_phenotype = harmonized_phenotype;
		this.pharmacogenomic_sample = pharmacogenomic_sample;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getHarmonized_genotype() {
		return harmonized_genotype;
	}

	public void setHarmonized_genotype(String harmonized_genotype) {
		this.harmonized_genotype = harmonized_genotype;
	}

	public String getHarmonized_phenotype() {
		return harmonized_phenotype;
	}

	public void setHarmonized_phenotype(String harmonized_phenotype) {
		this.harmonized_phenotype = harmonized_phenotype;
	}

	public String getPharmacogenomic_sample() {
		return pharmacogenomic_sample;
	}

	public void setPharmacogenomic_sample(String pharmacogenomic_sample) {
		this.pharmacogenomic_sample = pharmacogenomic_sample;
	}

	public LocalDateTime getDocumentation_date() {
		return documentation_date;
	}

	public void setDocumentation_date(LocalDateTime documentation_date) {
		this.documentation_date = documentation_date;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;

	}

	@Override
	public int hashCode() {
		return Objects
				.hash(id, pid, sample, gene, harmonized_genotype, harmonized_phenotype,
						pharmacogenomic_sample
				);
	}
}
