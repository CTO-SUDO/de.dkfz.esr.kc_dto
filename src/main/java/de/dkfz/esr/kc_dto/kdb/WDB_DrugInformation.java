package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.kc_dto.comparator.WDBTypeTagsEnumComparator;
import de.dkfz.esr.kc_dto.enums.BiomarkerDataTypeEnum;
import de.dkfz.esr.kc_dto.enums.DrugTypeEnum;
import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.expressionbuilder.DrugExpressionLevel1;
import de.dkfz.esr.kc_dto.kc_pool.EvidenceLevel;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.jsoup.Jsoup;

public class WDB_DrugInformation extends AWDB_InformationWithReference implements Cloneable,
		Comparable<WDB_DrugInformation> {

	private String level_of_evidence;
	private BigDecimal level_of_evidence_score;
	private String level_of_evidence_source;
	private String level_of_evidence_text;
	private String effect_of_drug;
	private String prescription_information;
	private WDB_Drug drug;
	private DrugExpressionLevel1 drug_expression;
	private BiomarkerDataTypeEnum biomarker_type;
	private List<String> tags;
	private String alteration;
	private String entity;
	private String biomarker;
	private String fusion;
	private Boolean target_pos_neg;
	private Boolean alteration_pos_neg;
	private Boolean entity_pos_neg;
	private String evidence_text;
	private Boolean v_tag;

	public WDB_DrugInformation(UUID id, UUID origin_id, UUID parent_id, Integer origin_id_readable,
			List<String> tags,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text,
			WDBStateEnum state, String knowledgebase, String effect_of_drug,
			String prescription_information, WDB_Drug drug, DrugExpressionLevel1 drug_expression,
			List<WDB_Reference> references, BiomarkerDataTypeEnum biomarker_type,
			String alteration, String entity, String user, String biomarker, String fusion,
			Boolean target_pos_neg, Boolean alteration_pos_neg, Boolean entity_pos_neg,
			String evidence_text, String source, String comment, LocalDateTime date, Boolean v_tag,
			String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		super(id, origin_id, parent_id, origin_id_readable,
				knowledgebase, user, comment, state, source,
				date, creator, creation_date, review_date,
				revision_flag, references);
		this.tags = tags;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.effect_of_drug = effect_of_drug;
		this.prescription_information = prescription_information;
		this.drug = drug;
		this.references = references;
		this.biomarker_type = biomarker_type;
		this.alteration = alteration;
		this.entity = entity;
		this.drug_expression = drug_expression;
		this.biomarker = biomarker;
		this.fusion = fusion;
		this.target_pos_neg = target_pos_neg;
		this.alteration_pos_neg = alteration_pos_neg;
		this.entity_pos_neg = entity_pos_neg;
		this.evidence_text = evidence_text;
		this.edited = false;
		this.v_tag = v_tag;
		this.revision_flag = revision_flag;
	}

	public WDB_DrugInformation(List<String> tags,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text,
			WDBStateEnum state, String knowledgebase, String effect_of_drug,
			String prescription_information, WDB_Drug drug, DrugExpressionLevel1 drug_expression,
			List<WDB_Reference> references, BiomarkerDataTypeEnum biomarker_type,
			String alteration, String entity, String user, String biomarker, String fusion,
			Boolean target_pos_neg, Boolean alteration_pos_neg, Boolean entity_pos_neg,
			String evidence_text, String source, String comment, LocalDateTime date, Boolean v_tag,
			String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		super(WDB_DrugInformation.class + biomarker + (drug != null ? drug : ""),
				knowledgebase, user, comment, state, source,
				date, creator, creation_date, review_date,
				revision_flag, references);
		this.tags = tags;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.effect_of_drug = effect_of_drug;
		this.prescription_information = prescription_information;
		this.drug = drug;
		this.drug_expression = drug_expression;
		this.biomarker_type = biomarker_type;
		this.alteration = alteration;
		this.entity = entity;
		this.biomarker = biomarker;
		this.fusion = fusion;
		this.target_pos_neg = target_pos_neg;
		this.alteration_pos_neg = alteration_pos_neg;
		this.entity_pos_neg = entity_pos_neg;
		this.evidence_text = evidence_text;
		this.edited = false;
		this.v_tag = v_tag;
	}

	public WDB_DrugInformation() {
		this.edited = false;
	}

	public List<String> getTags() {
		if (tags == null) {
			this.tags = new ArrayList<>();
		}
		tags.sort(new WDBTypeTagsEnumComparator());
		return tags;
	}

	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public String[] getTagsArray() {
		return getTags().toArray(new String[0]);
	}

	public void setTagsArray(String[] tags) {
		this.tags = Arrays.stream(tags).collect(Collectors.toList());
	}

	public String getTagsAsString() {
		return getTags().stream().map(String::toString).collect(Collectors.joining(", "));
	}

	public String getDrugName() {

		return drug_expression != null ? drug_expression.getOutput()
				: (drug != null ? drug.getName() : "");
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

	public WDB_DrugInformation getCopy(String user, String knowledgebase) {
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
		WDB_DrugInformation di = new WDB_DrugInformation(newId, newId, this.id, null, this.tags, null,
				null,
				null, null,
				WDBStateEnum.PENDING, knowledgebase != null ? knowledgebase : this.knowledgebase,
				effect_of_drug,
				prescription_information, drug,
				getDrug_expression(),
				references, biomarker_type,
				alteration, entity, user != null ? user : this.user, biomarker, fusion,
				target_pos_neg, alteration_pos_neg, entity_pos_neg,
				evidence_text,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				comment,
				LocalDateTime.now(), v_tag, user, LocalDateTime.now(), null, false);
		di.setEdited(true);
		return di;
	}

	public void setNewVersion(boolean newVersion) {
		this.newVersion = newVersion;
	}

	public WDB_DrugInformation getNewVersion(String user, String knowledgebase) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now() + this.origin_id_readable);
		List<WDB_Reference> references = new ArrayList<>();
		if (this.references != null) {
			for (WDB_Reference ref : this.references) {
				try {
					references.add(ref.clone());
				} catch (CloneNotSupportedException ignore) {
				}
			}
		}
		return new WDB_DrugInformation(newId, this.origin_id, this.parent_id, this.origin_id_readable,
				this.tags,
				level_of_evidence, level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text,
				state, knowledgebase != null ? knowledgebase : this.knowledgebase, effect_of_drug,
				prescription_information, drug, drug_expression,
				references, biomarker_type,
				alteration, entity, user != null ? user : this.user, biomarker, fusion,
				target_pos_neg, alteration_pos_neg, entity_pos_neg,
				evidence_text, source, comment, LocalDateTime.now(), v_tag, this.creator,
				this.creation_date, this.review_date, this.revision_flag);
	}

	public String getEvidence_textWithoutTags() {
		return evidence_text != null ? Jsoup.parse(evidence_text).text() : "";
	}

	@Override
	public int hashCode() {
		int ref_hash =
				references != null ? references.stream().map(Object::hashCode).collect(Collectors.toList())
						.stream().mapToInt(Integer::intValue).sum() : 0;
		return Objects
				.hash(id, origin_id, parent_id, origin_id_readable, level_of_evidence, state, knowledgebase,
						effect_of_drug, prescription_information, drug, drug_expression,
						biomarker_type, alteration, entity, user, biomarker, fusion, target_pos_neg,
						alteration_pos_neg, entity_pos_neg, evidence_text, source, comment, ref_hash, tags,
						creator, creation_date
				);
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
			WDB_DrugInformation s = (WDB_DrugInformation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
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

	public void setLevel_of_evidence_text(String level_of_evidence_text) {
		this.level_of_evidence_text = level_of_evidence_text;
	}

	public Boolean getV_tag() {
		return v_tag != null ? v_tag : false;
	}

	public void setV_tag(Boolean v_tag) {
		this.v_tag = v_tag;
	}

	public BiomarkerDataTypeEnum getBiomarker_type() {
		return biomarker_type;
	}

	public void setBiomarker_type(BiomarkerDataTypeEnum biomarker_type) {
		this.biomarker_type = biomarker_type;
	}

	public String getBiomarker() {
		return biomarker;
	}

	public void setBiomarker(String biomarker) {
		this.biomarker = biomarker;
	}

	public String getFusion() {
		return fusion;
	}

	public void setFusion(String fusion) {
		this.fusion = fusion;
	}

	public String getEvidence_text() {
		return evidence_text;
	}

	public void setEvidence_text(String evidence_text) {
		this.evidence_text = evidence_text;
	}

	public String getAlteration() {
		return alteration;
	}

	public void setAlteration(String alteration) {
		this.alteration = alteration;
	}

	public String getEntity() {
		return entity;
	}

	public void setEntity(String entity) {
		this.entity = entity;
	}

	public Boolean getTarget_pos_neg() {
		return target_pos_neg;
	}

	public void setTarget_pos_neg(Boolean target_pos_neg) {
		this.target_pos_neg = target_pos_neg;
	}

	public Boolean getAlteration_pos_neg() {
		return alteration_pos_neg;
	}

	public void setAlteration_pos_neg(Boolean alteration_pos_neg) {
		this.alteration_pos_neg = alteration_pos_neg;
	}

	public Boolean getEntity_pos_neg() {
		return entity_pos_neg;
	}

	public void setEntity_pos_neg(Boolean entity_pos_neg) {
		this.entity_pos_neg = entity_pos_neg;
	}

	public String getLevel_of_evidence() {
		return level_of_evidence;
	}

	public void setLevel_of_evidence(String level_of_evidence) {
		this.level_of_evidence = level_of_evidence;
	}

	public String getEffect_of_drug() {
		return effect_of_drug;
	}

	public void setEffect_of_drug(String effect_of_drug) {
		this.effect_of_drug = effect_of_drug;
	}

	public String getPrescription_information() {
		return prescription_information;
	}

	public void setPrescription_information(String prescription_information) {
		this.prescription_information = prescription_information;
	}

	public WDB_Drug getDrug() {
		return drug;
	}

	public void setDrug(WDB_Drug drug) {
		this.drug = drug;
	}

	public float getLevelOfEvidenceScoreFloat() {
		return level_of_evidence_score != null ? level_of_evidence_score.floatValue() : 0.0F;
	}

	public String getAlterationWithVTag() {
		if (v_tag != null && v_tag) {
			return "000" + getAlteration();
		} else {
			return getAlteration();
		}
	}

	@Override
	public int compareTo(WDB_DrugInformation other) {
		if (this.getAlterationWithVTag() == null && other.getAlterationWithVTag() == null) {
			return 0;
		} else if (this.getAlterationWithVTag() == null && other.getAlterationWithVTag() != null) {
			return -1;
		} else if (this.getAlterationWithVTag() != null && other.getAlterationWithVTag() == null) {
			return 1;
		} else if (this.getAlterationWithVTag() != null && other.getAlterationWithVTag() != null) {
			return this.getAlterationWithVTag().compareTo(other.getAlterationWithVTag());
		} else {
			return -2;
		}
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		WDB_DrugInformation clone = (WDB_DrugInformation) super.clone();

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
