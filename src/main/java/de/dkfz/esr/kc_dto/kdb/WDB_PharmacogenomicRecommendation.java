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

import de.dkfz.esr.kc_dto.enums.DrugTypeEnum;
import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.expressionbuilder.DrugExpressionLevel1;
import de.dkfz.esr.kc_dto.kc_pool.EvidenceLevel;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.jsoup.Jsoup;

public class WDB_PharmacogenomicRecommendation extends AWDB_InformationWithReference implements
		Comparable<WDB_PharmacogenomicRecommendation>, Cloneable {

	private String gene;
	private String harmonized_genotype;
	private String harmonized_phenotype;
	private WDB_Drug drug;
	private DrugExpressionLevel1 drug_expression;
	private String recommendation;

	private String level_of_evidence;
	private BigDecimal level_of_evidence_score;
	private String level_of_evidence_source;
	private String level_of_evidence_text;

	public WDB_PharmacogenomicRecommendation(UUID id, UUID origin_id, UUID parent_id,
			Integer origin_id_readable,
			String knowledgebase, String user, String comment, WDBStateEnum state, String source,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			Boolean revision_flag, List<WDB_Reference> references, String gene,
			String harmonized_genotype,
			String harmonized_phenotype, WDB_Drug drug, DrugExpressionLevel1 drug_expression,
			String recommendation,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text) {
		super(id, origin_id, parent_id, origin_id_readable,
				knowledgebase, user, comment, state, source,
				date, creator, creation_date, review_date,
				revision_flag, references);
		this.gene = gene;
		this.harmonized_genotype = harmonized_genotype;
		this.harmonized_phenotype = harmonized_phenotype;
		this.drug = drug;
		this.recommendation = recommendation;
		this.drug_expression = drug_expression;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
	}

	public float getLevelOfEvidenceScoreFloat() {
		return level_of_evidence_score != null ? level_of_evidence_score.floatValue() : 0.0F;
	}

	public WDB_PharmacogenomicRecommendation(
			String knowledgebase, String user, String comment, WDBStateEnum state, String source,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			Boolean revision_flag, List<WDB_Reference> references, String gene,
			String harmonized_genotype,
			String harmonized_phenotype, WDB_Drug drug, DrugExpressionLevel1 drug_expression,
			String recommendation,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text) {
		super(WDB_PharmacogenomicRecommendation.class + gene + (drug != null ? drug : "")
						+ harmonized_genotype + harmonized_phenotype,
				knowledgebase, user, comment, state, source,
				date, creator, creation_date, review_date,
				revision_flag, references);
		this.gene = gene;
		this.harmonized_genotype = harmonized_genotype;
		this.harmonized_phenotype = harmonized_phenotype;
		this.drug_expression = drug_expression;
		this.drug = drug;
		this.recommendation = recommendation;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
	}

	public String getLevel_of_evidence() {
		return level_of_evidence;
	}

	public void setLevel_of_evidence(String level_of_evidence) {
		this.level_of_evidence = level_of_evidence;
	}

	public BigDecimal getLevel_of_evidence_score() {
		return level_of_evidence_score;
	}

	public void setLevel_of_evidence_score(BigDecimal level_of_evidence_score) {
		this.level_of_evidence_score = level_of_evidence_score;
	}

	public String getLevel_of_evidence_source() {
		return level_of_evidence_source;
	}

	public void setLevel_of_evidence_source(String level_of_evidence_source) {
		this.level_of_evidence_source = level_of_evidence_source;
	}

	public String getLevel_of_evidence_text() {
		return level_of_evidence_text;
	}

	private transient String old_recommendation;
	private transient boolean new_assignment = false;

	public String getOld_recommendation() {
		return old_recommendation;
	}

	public void setOld_recommendation(String old_recommendation) {
		this.old_recommendation = old_recommendation;
	}

	public boolean isNew_assignment() {
		return new_assignment;
	}

	public void setNew_assignment(boolean new_assignment) {
		this.new_assignment = new_assignment;
	}

	public WDB_PharmacogenomicRecommendation() {
	}

	public void setLevel_of_evidence_text(String level_of_evidence_text) {
		this.level_of_evidence_text = level_of_evidence_text;
	}

	public DrugExpressionLevel1 getDrug_expression() {
		if (this.drug_expression == null) {
			drug_expression = new DrugExpressionLevel1();
			drug_expression.getLevel2().get(0).getLevel3().get(0).getDrugexpression().get(0)
					.setFreetext(getDrug());
			drug_expression.getLevel2().get(0).getLevel3().get(0).getDrugexpression().get(0)
					.setDrugOrFreetext(true);
		}
		return drug_expression;
	}

	public void setDrug_expression(DrugExpressionLevel1 drug_expression) {
		this.drug_expression = drug_expression;
	}

	public WDB_PharmacogenomicRecommendation getCopy(String user, String knowledgebase) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now());
		List<WDB_Reference> references = new ArrayList<>();
		if (this.references != null) {
			for (WDB_Reference ref : this.references) {
				try {
					WDB_Reference ref_clone = ref.clone();
					ref_clone.setLevel_of_evidence(null);
					ref_clone.setLevel_of_evidence_score(null);
					ref_clone.setLevel_of_evidence_text(null);
					ref_clone.setLevel_of_evidence_source(null);
					ref_clone.setUser(user);
					ref.setKnowledgebase(knowledgebase);
					references.add(ref.clone());
				} catch (CloneNotSupportedException ignore) {
				}
			}
		}
		WDB_PharmacogenomicRecommendation di = new WDB_PharmacogenomicRecommendation(newId, newId,
				this.id, null,
				knowledgebase != null ? knowledgebase : this.knowledgebase, user != null ? user : this.user,
				comment, WDBStateEnum.PENDING,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				LocalDateTime.now(), creator, LocalDateTime.now(), null, false, references, gene,
				harmonized_genotype,
				harmonized_phenotype, drug, getDrug_expression(), recommendation, null, null, null, null);
		di.setEdited(true);
		return di;
	}

	public WDB_PharmacogenomicRecommendation getNewVersion(String user, String knowledgebase) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now() + this.origin_id_readable);
		List<WDB_Reference> references = new ArrayList<>();
		if (this.references != null) {
			for (WDB_Reference ref : this.references) {
				try {
					WDB_Reference ref_clone = ref.clone();
					ref_clone.setLevel_of_evidence(null);
					ref_clone.setLevel_of_evidence_score(null);
					ref_clone.setLevel_of_evidence_text(null);
					ref_clone.setLevel_of_evidence_source(null);
					ref_clone.setUser(user);
					ref.setKnowledgebase(knowledgebase);
					references.add(ref.clone());
				} catch (CloneNotSupportedException ignore) {
				}
			}
		}

		return new WDB_PharmacogenomicRecommendation(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				knowledgebase != null ? knowledgebase : this.knowledgebase, user != null ? user : this.user,
				comment, state, source, LocalDateTime.now(), this.creator, this.creation_date,
				this.review_date, this.revision_flag, references,
				gene, harmonized_genotype, harmonized_phenotype, drug, drug_expression, recommendation,
				level_of_evidence, level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text
		);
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

	public WDB_Drug getDrug() {
		return drug;
	}

	public void setDrug(WDB_Drug drug) {
		this.drug = drug;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}


	public String getDrugName() {

		return drug_expression != null ? drug_expression.getOutput()
				: (drug != null ? drug.getName() : "");
	}

	@Override
	public int hashCode() {
		int ref_hash =
				references != null ? references.stream().map(Object::hashCode).collect(Collectors.toList())
						.stream().mapToInt(Integer::intValue).sum() : 0;
		return Objects
				.hash(getId(), getOrigin_id(), getParent_id(), getOrigin_id_readable(),
						getState(), getKnowledgebase(), getUser(), getComment(), getCreator(),
						getCreation_date(), getSource(),
						getGene(), getHarmonized_genotype(), getHarmonized_phenotype(), getDrug(),
						getRecommendation(), ref_hash
				);
	}

	public String getRecommendationWithoutTags() {
		return recommendation != null ? Jsoup.parse(recommendation).text() : "";
	}

	public EvidenceLevel getSimpleEvidenceLevel() {
		if (level_of_evidence != null) {
			return new EvidenceLevel(this.level_of_evidence, this.level_of_evidence_score,
					this.level_of_evidence_source, this.level_of_evidence_text
			);
		} else {
			return new EvidenceLevel("Select an evidence level", BigDecimal.valueOf(-1000.0), "",
					"");
		}
	}

	public void setSimpleEvidenceLevel(EvidenceLevel evidenceLevel) {
		if (evidenceLevel != null) {
			this.level_of_evidence = evidenceLevel.getEvidence_level();
			this.level_of_evidence_score = evidenceLevel.getScore();
			this.level_of_evidence_source = evidenceLevel.getSource();
			this.level_of_evidence_text = evidenceLevel.getText();
		} else {
			this.level_of_evidence = null;
			this.level_of_evidence_score = null;
			this.level_of_evidence_source = null;
			this.level_of_evidence_text = null;
		}
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			WDB_PharmacogenomicRecommendation s = (WDB_PharmacogenomicRecommendation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public int compareTo(WDB_PharmacogenomicRecommendation o) {
		return getDrug().compareTo(o.getDrug());
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		WDB_PharmacogenomicRecommendation clone = (WDB_PharmacogenomicRecommendation) super.clone();

		List<WDB_Reference> references = new ArrayList<>();
		for (WDB_Reference reference : this.references) {
			references.add(reference.clone());
		}
		clone.setReferences(references);

		clone.setDrug(getDrug() != null ? getDrug() : new WDB_Drug(DrugTypeEnum.DRUG, ""));
		clone.setDrug_expression(getDrug_expression() != null ? getDrug_expression() : null);
		return clone;
	}
}
