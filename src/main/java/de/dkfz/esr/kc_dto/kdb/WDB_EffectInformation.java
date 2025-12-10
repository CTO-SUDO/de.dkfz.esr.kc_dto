package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.kc_dto.comparator.WDBTypeTagsEnumComparator;
import de.dkfz.esr.kc_dto.enums.BiomarkerDataTypeEnum;
import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.kc_pool.EvidenceLevel;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

public class WDB_EffectInformation extends AWDB_InformationWithReference implements Cloneable,
		Comparable<WDB_EffectInformation> {

	private String level_of_evidence;
	private BigDecimal level_of_evidence_score;
	private String level_of_evidence_source;
	private String level_of_evidence_text;

	private BiomarkerDataTypeEnum biomarker_type;

	private List<String> tags;
	private String alteration;
	private String biomarker;
	private String fusion;
	private Boolean target_pos_neg;
	private Boolean alteration_pos_neg;
	private WDB_Effect effect;
	private Boolean v_tag;

	public WDB_EffectInformation(UUID id, UUID origin_id, UUID parent_id, Integer origin_id_readable,
			List<String> tags,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text,
			BiomarkerDataTypeEnum biomarker_type, String alteration, String biomarker,
			String fusion, Boolean target_pos_neg, Boolean alteration_pos_neg,
			WDBStateEnum state, String knowledgebase, WDB_Effect effect,
			List<WDB_Reference> references, String user, String source, String comment,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		this.id = id;
		this.origin_id = origin_id;
		this.parent_id = parent_id;
		this.origin_id_readable = origin_id_readable;
		this.tags = tags;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.biomarker_type = biomarker_type;
		this.alteration = alteration;
		this.biomarker = biomarker;
		this.fusion = fusion;
		this.target_pos_neg = target_pos_neg;
		this.alteration_pos_neg = alteration_pos_neg;
		this.state = state;
		this.knowledgebase = knowledgebase;
		this.effect = effect;
		this.references = references;
		this.user = user;
		this.source = source;
		this.comment = comment;
		this.date = date;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_EffectInformation(UUID id, UUID origin_id, UUID parent_id, Integer origin_id_readable,
			List<String> tags,
			String level_of_evidence,
			String level_of_evidence_source,
			BiomarkerDataTypeEnum biomarker_type, String alteration, String biomarker,
			String fusion, Boolean target_pos_neg, Boolean alteration_pos_neg,
			WDBStateEnum state, String knowledgebase, WDB_Effect effect,
			List<WDB_Reference> references, String user, String source, String comment,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		this.id = id;
		this.origin_id = origin_id;
		this.parent_id = parent_id;
		this.origin_id_readable = origin_id_readable;
		this.tags = tags;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_source = level_of_evidence_source;
		this.biomarker_type = biomarker_type;
		this.alteration = alteration;
		this.biomarker = biomarker;
		this.fusion = fusion;
		this.target_pos_neg = target_pos_neg;
		this.alteration_pos_neg = alteration_pos_neg;
		this.state = state;
		this.knowledgebase = knowledgebase;
		this.effect = effect;
		this.references = references;
		this.user = user;
		this.source = source;
		this.comment = comment;
		this.date = date;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_EffectInformation(List<String> tags,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text,
			BiomarkerDataTypeEnum biomarker_type, String alteration, String biomarker,
			String fusion, Boolean target_pos_neg, Boolean alteration_pos_neg,
			WDBStateEnum state, String knowledgebase, WDB_Effect effect,
			List<WDB_Reference> references, String user, String source, String comment,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				WDB_EffectInformation.class + biomarker + (effect != null ? effect : "") + alteration
						+ LocalDateTime.now()
						+ new Random().nextFloat());
		this.id = newId;
		this.origin_id = newId;
		this.tags = tags;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.biomarker_type = biomarker_type;
		this.alteration = alteration;
		this.biomarker = biomarker;
		this.fusion = fusion;
		this.target_pos_neg = target_pos_neg;
		this.alteration_pos_neg = alteration_pos_neg;
		this.state = state;
		this.knowledgebase = knowledgebase;
		this.effect = effect;
		this.references = references;
		this.user = user;
		this.source = source;
		this.comment = comment;
		this.date = date;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_EffectInformation() {
		this.edited = false;
	}

	public float getLevelOfEvidenceScoreFloat() {
		return level_of_evidence_score != null ? level_of_evidence_score.floatValue() : 0.0F;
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

	@Deprecated
	public WDB_EffectInformation getCopy() {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now());
		List<WDB_Reference> references = new ArrayList<>();
		if (this.references != null) {
			for (WDB_Reference ref : this.references) {
				try {
					references.add(ref.clone());
				} catch (CloneNotSupportedException ignore) {
				}
			}
		}
		return new WDB_EffectInformation(newId, newId, this.id, null, this.tags, level_of_evidence,
				level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text,
				biomarker_type, alteration, biomarker,
				fusion, target_pos_neg, alteration_pos_neg,
				WDBStateEnum.PENDING, knowledgebase, effect,
				references, user,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				comment,
				LocalDateTime.now(), null, LocalDateTime.now(), null, false);
	}

	public WDB_EffectInformation getCopy(String user, String knowledgebase) {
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
		WDB_EffectInformation ei = new WDB_EffectInformation(newId, newId, this.id, null, this.tags,
				level_of_evidence,
				level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text,
				biomarker_type, alteration, biomarker,
				fusion, target_pos_neg, alteration_pos_neg,
				WDBStateEnum.PENDING, knowledgebase, effect,
				references, user,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				comment,
				LocalDateTime.now(), user, LocalDateTime.now(), null, false);
		ei.setEdited(true);
		return ei;
	}

	public WDB_EffectInformation getNewVersion(String user, String knowledgebase) {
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
		return new WDB_EffectInformation(newId, this.origin_id, this.parent_id, this.origin_id_readable,
				this.tags,
				level_of_evidence, level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text,
				biomarker_type, alteration, biomarker,
				fusion, target_pos_neg, alteration_pos_neg,
				state, knowledgebase, effect,
				references, user, source, comment, LocalDateTime.now(),
				this.creator,
				this.creation_date, this.review_date, this.revision_flag);
	}

	public WDB_EffectInformation getNewVersionForReview(String user, String knowledgebase) {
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
		return new WDB_EffectInformation(newId, this.origin_id, this.parent_id, this.origin_id_readable,
				this.tags,
				level_of_evidence, level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text,
				biomarker_type, alteration, biomarker,
				fusion, target_pos_neg, alteration_pos_neg,
				state, knowledgebase, effect,
				references, user, source, comment, LocalDateTime.now(),
				this.creator,
				this.creation_date, LocalDateTime.now(), this.revision_flag);
	}

	public WDB_EffectInformation getNewVersion() {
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
		return new WDB_EffectInformation(newId, this.origin_id, this.parent_id, this.origin_id_readable,
				this.tags,
				level_of_evidence, level_of_evidence_score,
				level_of_evidence_source, level_of_evidence_text,
				biomarker_type, alteration, biomarker,
				fusion, target_pos_neg, alteration_pos_neg,
				state, knowledgebase, effect,
				references, user, source, comment, LocalDateTime.now(), this.creator,
				this.creation_date, this.review_date, this.revision_flag);
	}

	public Boolean getV_tag() {
		return v_tag != null ? v_tag : false;
	}

	public void setV_tag(Boolean v_tag) {
		this.v_tag = v_tag;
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

	@Override
	public int hashCode() {
		int ref_hash =
				references != null ? references.stream().map(Object::hashCode).collect(Collectors.toList())
						.stream().mapToInt(Integer::intValue).sum() : 0;
		return Objects
				.hash(id, origin_id, parent_id, origin_id_readable, level_of_evidence, biomarker_type,
						alteration,
						biomarker, fusion,
						target_pos_neg, alteration_pos_neg, state, knowledgebase, effect, ref_hash, user,
						source, tags, creator, creation_date, creator, creation_date
				);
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
			WDB_EffectInformation s = (WDB_EffectInformation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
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

	public BiomarkerDataTypeEnum getBiomarker_type() {
		return biomarker_type;
	}

	public void setBiomarker_type(BiomarkerDataTypeEnum biomarker_type) {
		this.biomarker_type = biomarker_type;
	}

	public String getAlteration() {
		return alteration;
	}

	public void setAlteration(String alteration) {
		this.alteration = alteration;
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

	public String getLevel_of_evidence() {
		return level_of_evidence;
	}

	public void setLevel_of_evidence(String level_of_evidence) {
		this.level_of_evidence = level_of_evidence;
	}

	public WDB_Effect getEffect() {
		return effect != null ? effect : new WDB_Effect("", "");
	}

	public void setEffect(WDB_Effect effect) {
		this.effect = effect;
	}

	public String getFullEffect() {
		return (this.getBiomarker_type() != null ? this.getBiomarker_type() + ": " : "") + (
				this.getEffect() != null ? this.getEffect().getEffect() : "");
	}

	@Override
	public int compareTo(WDB_EffectInformation other) {
		if (this.getFullEffect() == null && other.getFullEffect() == null) {
			return 0;
		} else if (this.getFullEffect() == null && other.getFullEffect() != null) {
			return -1;
		} else if (this.getFullEffect() != null && other.getFullEffect() == null) {
			return 1;
		} else if (this.getFullEffect() != null && other.getFullEffect() != null) {
			return this.getFullEffect().compareTo(other.getFullEffect());
		} else {
			return -2;
		}
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		WDB_EffectInformation clone = (WDB_EffectInformation) super.clone();

		List<WDB_Reference> references = new ArrayList<>();
		for (WDB_Reference reference : this.references) {
			references.add(reference.clone());
		}
		clone.setReferences(references);

		clone.setEffect((WDB_Effect) this.getEffect().clone());

		return clone;
	}
}
