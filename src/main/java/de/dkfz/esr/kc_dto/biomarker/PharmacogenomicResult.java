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

import de.dkfz.esr.kc_dto.kdb.AWDB_Information;
import de.dkfz.esr.kc_dto.kdb.WDB_PharmacogenomicRecommendation;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.jsoup.Jsoup;

public class PharmacogenomicResult extends Pharmacogenomic implements IBiomarkerType,
		Comparable<PharmacogenomicResult>, Cloneable {

	private String stargazer_genotype;
	private String stargazer_curated_genotype;
	private String stargazer_genotype_tags;
	private String aldy_genotype;
	private String aldy_curated_genotype;
	private String aldy_genotype_tags;
	private String pypgx_genotype;
	private String pypgx_curated_genotype;
	private String pypgx_genotype_tags;
	private String cyrius_genotype;
	private String cyrius_curated_genotype;
	private String cyrius_genotype_tags;
	private String stargazer_phenotype;
	private String pypgx_phenotype;
	private String stargazer_dip_sv;
	private String pypgx_cnv;
	private String harmonization_comment;
	private String harm_allele1;
	private String harm_allele2;

	private List<PharmacogenomicRecommendation> recommendations;
	private List<WDB_PharmacogenomicRecommendation> wdb_recommendations;

	public PharmacogenomicResult(UUID id, String pid, String sample, String gene,
			String harmonized_genotype, String harmonized_phenotype, String pharmacogenomic_sample,
			LocalDateTime documentation_date, LocalDateTime entry_date, String stargazer_genotype,
			String stargazer_curated_genotype, String stargazer_genotype_tags, String aldy_genotype,
			String aldy_curated_genotype, String aldy_genotype_tags, String pypgx_genotype,
			String pypgx_curated_genotype, String pypgx_genotype_tags, String cyrius_genotype,
			String cyrius_curated_genotype, String cyrius_genotype_tags, String stargazer_phenotype,
			String pypgx_phenotype, String stargazer_dip_sv, String pypgx_cnv,
			String harmonization_comment,
								 String harm_allele1, String harm_allele2,
								 List<PharmacogenomicRecommendation> recommendations,
								 List<WDB_PharmacogenomicRecommendation> wdb_recommendations) {
		super(id, pid, sample, gene, harmonized_genotype, harmonized_phenotype, pharmacogenomic_sample,
				documentation_date, entry_date);
		this.stargazer_genotype = stargazer_genotype;
		this.stargazer_curated_genotype = stargazer_curated_genotype;
		this.stargazer_genotype_tags = stargazer_genotype_tags;
		this.aldy_genotype = aldy_genotype;
		this.aldy_curated_genotype = aldy_curated_genotype;
		this.aldy_genotype_tags = aldy_genotype_tags;
		this.pypgx_genotype = pypgx_genotype;
		this.pypgx_curated_genotype = pypgx_curated_genotype;
		this.pypgx_genotype_tags = pypgx_genotype_tags;
		this.cyrius_genotype = cyrius_genotype;
		this.cyrius_curated_genotype = cyrius_curated_genotype;
		this.cyrius_genotype_tags = cyrius_genotype_tags;
		this.stargazer_phenotype = stargazer_phenotype;
		this.pypgx_phenotype = pypgx_phenotype;
		this.stargazer_dip_sv = stargazer_dip_sv;
		this.pypgx_cnv = pypgx_cnv;
		this.harmonization_comment = harmonization_comment;
		this.harm_allele1 = harm_allele1;
		this.harm_allele2 = harm_allele2;
		this.recommendations = recommendations;
		this.wdb_recommendations = wdb_recommendations;
	}

	public String getName() {
		return getGene() + " (" + getHarmonized() + ")";
	}

	public List<String> getKnowledgebases() {
		List<String> knowledgebases = new ArrayList<>();
		knowledgebases.addAll(getRecommendations().stream().map(
				PharmacogenomicRecommendation::getKnowledgebase).collect(
				Collectors.toList()));
		knowledgebases.addAll(
				getWdb_recommendations().stream().map(AWDB_Information::getKnowledgebase).collect(
						Collectors.toList()));
		return knowledgebases.stream().distinct().sorted().collect(Collectors.toList());
	}

	public String getKnowledgebasesString() {
		return String.join("; ", getKnowledgebases());
	}

	public String getCharacteristics() {
		StringBuilder result = new StringBuilder();
		if (getHarmonized_phenotype() != null && !getHarmonized_phenotype().isEmpty()) {
			result.append(getHarmonized_phenotype()).append("/ ");
		}
		if (getHarmonized_genotype() != null && !getHarmonized_genotype().isEmpty()) {
			result.append(getHarmonized_genotype()).append("/ ");
		}
		if (harmonization_comment != null && !harmonization_comment.isEmpty()) {
			result.append(harmonization_comment).append("/ ");
		}
		if (stargazer_genotype != null && !stargazer_genotype.isEmpty()) {
			result.append(stargazer_genotype).append("/ ");
		}
		if (stargazer_genotype_tags != null && !stargazer_genotype_tags.isEmpty()) {
			result.append(stargazer_genotype_tags).append("/ ");
		}
		if (aldy_genotype != null && !aldy_genotype.isEmpty()) {
			result.append(aldy_genotype).append("/ ");
		}
		if (aldy_curated_genotype != null && !aldy_curated_genotype.isEmpty()) {
			result.append(aldy_curated_genotype).append("/ ");
		}
		if (aldy_genotype_tags != null && !aldy_genotype_tags.isEmpty()) {
			result.append(aldy_genotype_tags).append("/ ");
		}
		if (pypgx_genotype != null && !pypgx_genotype.isEmpty()) {
			result.append(pypgx_genotype).append("/ ");
		}
		if (pypgx_curated_genotype != null && !pypgx_curated_genotype.isEmpty()) {
			result.append(pypgx_curated_genotype).append("/ ");
		}
		if (pypgx_genotype_tags != null && !pypgx_genotype_tags.isEmpty()) {
			result.append(pypgx_genotype_tags).append("/ ");
		}
		if (cyrius_genotype != null && !cyrius_genotype.isEmpty()) {
			result.append(cyrius_genotype).append("/ ");
		}
		if (cyrius_curated_genotype != null && !cyrius_curated_genotype.isEmpty()) {
			result.append(cyrius_curated_genotype).append("/ ");
		}
		if (cyrius_genotype_tags != null && !cyrius_genotype_tags.isEmpty()) {
			result.append(cyrius_genotype_tags).append("/ ");
		}
		if (stargazer_phenotype != null && !stargazer_phenotype.isEmpty()) {
			result.append(stargazer_phenotype).append("/ ");
		}
		if (pypgx_phenotype != null && !pypgx_phenotype.isEmpty()) {
			result.append(pypgx_phenotype).append("/ ");
		}
		if (stargazer_dip_sv != null && !stargazer_dip_sv.isEmpty()) {
			result.append(stargazer_dip_sv).append("/ ");
		}
		if (pypgx_cnv != null && !pypgx_cnv.isEmpty()) {
			result.append(pypgx_cnv).append("/ ");
		}
		if (harm_allele1 != null && !harm_allele1.isEmpty()) {
			result.append(harm_allele1).append("/ ");
		}
		if (harm_allele2 != null && !harm_allele2.isEmpty()) {
			result.append(stargazer_dip_sv).append("/ ");
		}
		return result.toString();
	}

	public String getHarmonized() {
		return getHarmonized_genotype() + "; " + getHarmonized_phenotype();
	}

	public List<String> getAllRecommendations() {
		List<String> recs = new ArrayList<>();
		recs.addAll(
				getWdb_recommendations().stream()
						.map(
								a -> "<b>" + a.getDrugName() + "</b>" + ": <i>" + Jsoup.parse(a.getRecommendation())
										.text() + "</i> (" + a.getKnowledgebase() + ")")
						.distinct().collect(
								Collectors.toList()));
		recs.addAll(
				getRecommendations().stream().map(
								a -> "<b>" + a.getDrugName() + "</b>" + ": " + Jsoup.parse(a.getRecommendation()).text()
										+ " (" + a.getKnowledgebase() + ")")
						.distinct().collect(
								Collectors.toList()));
		return recs.stream().sorted().collect(Collectors.toList());
	}

	public String getAllRecommendationsString() {
		return String.join("; ", getAllRecommendations());
	}

	public List<WDB_PharmacogenomicRecommendation> getWdb_recommendations() {
		if (this.wdb_recommendations != null) {
			this.wdb_recommendations.sort(null);
		} else {
			this.wdb_recommendations = new ArrayList<>();
		}
		return this.wdb_recommendations;
	}

	public PharmacogenomicResult() {
		super();
	}

	public void setWdb_recommendations(List<WDB_PharmacogenomicRecommendation> wdb_recommendations) {
		this.wdb_recommendations = wdb_recommendations;
	}

	public List<PharmacogenomicRecommendation> getRecommendations() {
		if (this.recommendations != null) {
			this.recommendations.sort(null);
		} else {
			this.recommendations = new ArrayList<>();
		}
		return this.recommendations;
	}

	public void setRecommendations(
			List<PharmacogenomicRecommendation> recommendations) {
		this.recommendations = recommendations;
	}

	public String getStargazer_genotype() {
		return stargazer_genotype;
	}

	public void setStargazer_genotype(String stargazer_genotype) {
		this.stargazer_genotype = stargazer_genotype;
	}

	public String getStargazer_curated_genotype() {
		return stargazer_curated_genotype;
	}

	public void setStargazer_curated_genotype(String stargazer_curated_genotype) {
		this.stargazer_curated_genotype = stargazer_curated_genotype;
	}

	public String getStargazer_genotype_tags() {
		return stargazer_genotype_tags;
	}

	public void setStargazer_genotype_tags(String stargazer_genotype_tags) {
		this.stargazer_genotype_tags = stargazer_genotype_tags;
	}

	public String getAldy_genotype() {
		return aldy_genotype;
	}

	public void setAldy_genotype(String aldy_genotype) {
		this.aldy_genotype = aldy_genotype;
	}

	public String getAldy_curated_genotype() {
		return aldy_curated_genotype;
	}

	public void setAldy_curated_genotype(String aldy_curated_genotype) {
		this.aldy_curated_genotype = aldy_curated_genotype;
	}

	public String getAldy_genotype_tags() {
		return aldy_genotype_tags;
	}

	public void setAldy_genotype_tags(String aldy_genotype_tags) {
		this.aldy_genotype_tags = aldy_genotype_tags;
	}

	public String getPypgx_genotype() {
		return pypgx_genotype;
	}

	public void setPypgx_genotype(String pypgx_genotype) {
		this.pypgx_genotype = pypgx_genotype;
	}

	public String getPypgx_curated_genotype() {
		return pypgx_curated_genotype;
	}

	public void setPypgx_curated_genotype(String pypgx_curated_genotype) {
		this.pypgx_curated_genotype = pypgx_curated_genotype;
	}

	public String getPypgx_genotype_tags() {
		return pypgx_genotype_tags;
	}

	public void setPypgx_genotype_tags(String pypgx_genotype_tags) {
		this.pypgx_genotype_tags = pypgx_genotype_tags;
	}

	public String getCyrius_genotype() {
		return cyrius_genotype;
	}

	public void setCyrius_genotype(String cyrius_genotype) {
		this.cyrius_genotype = cyrius_genotype;
	}

	public String getCyrius_curated_genotype() {
		return cyrius_curated_genotype;
	}

	public void setCyrius_curated_genotype(String cyrius_curated_genotype) {
		this.cyrius_curated_genotype = cyrius_curated_genotype;
	}

	public String getCyrius_genotype_tags() {
		return cyrius_genotype_tags;
	}

	public void setCyrius_genotype_tags(String cyrius_genotype_tags) {
		this.cyrius_genotype_tags = cyrius_genotype_tags;
	}

	public String getStargazer_phenotype() {
		return stargazer_phenotype;
	}

	public void setStargazer_phenotype(String stargazer_phenotype) {
		this.stargazer_phenotype = stargazer_phenotype;
	}

	public String getPypgx_phenotype() {
		return pypgx_phenotype;
	}

	public void setPypgx_phenotype(String pypgx_phenotype) {
		this.pypgx_phenotype = pypgx_phenotype;
	}

	public String getStargazer_dip_sv() {
		return stargazer_dip_sv;
	}

	public void setStargazer_dip_sv(String stargazer_dip_sv) {
		this.stargazer_dip_sv = stargazer_dip_sv;
	}

	public String getPypgx_cnv() {
		return pypgx_cnv;
	}

	public void setPypgx_cnv(String pypgx_cnv) {
		this.pypgx_cnv = pypgx_cnv;
	}

	public String getHarmonization_comment() {
		return harmonization_comment;
	}

	public void setHarmonization_comment(String harmonization_comment) {
		this.harmonization_comment = harmonization_comment;
	}

	public String getHarm_allele1() {
		return harm_allele1;
	}

	public void setHarm_allele1(String harm_allele1) {
		this.harm_allele1 = harm_allele1;
	}

	public String getHarm_allele2() {
		return harm_allele2;
	}

	public void setHarm_allele2(String harm_allele2) {
		this.harm_allele2 = harm_allele2;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(getId(), getPid(), getSample(), getGene(), getHarmonized_genotype(),
						getHarmonized_phenotype(),
						getPharmacogenomic_sample(), stargazer_genotype,
						stargazer_curated_genotype, stargazer_genotype_tags, aldy_genotype,
						aldy_curated_genotype, aldy_genotype_tags, pypgx_genotype,
						pypgx_curated_genotype, pypgx_genotype_tags, cyrius_genotype,
						cyrius_curated_genotype, cyrius_genotype_tags, stargazer_phenotype,
						pypgx_phenotype, stargazer_dip_sv, pypgx_cnv,
						harmonization_comment,
						harm_allele1, harm_allele2
				);
	}

	@Override
	public PharmacogenomicResult clone() throws CloneNotSupportedException {
		PharmacogenomicResult clone = (PharmacogenomicResult) super.clone();
		if (this.getRecommendations() != null) {
			List<PharmacogenomicRecommendation> recs = new ArrayList<>();
			for (PharmacogenomicRecommendation rec : this.getRecommendations()) {
				recs.add(rec.clone());
			}
			clone.setRecommendations(recs);
		} else {
			clone.setRecommendations(null);
		}
		return clone;
	}

	@Override
	public int compareTo(PharmacogenomicResult o) {
		return getGene().compareTo(o.getGene());
	}
}
