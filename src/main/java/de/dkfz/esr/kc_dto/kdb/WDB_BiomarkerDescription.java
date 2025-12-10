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

public class WDB_BiomarkerDescription extends AWDB_InformationWithReference implements Cloneable,
		Comparable<WDB_BiomarkerDescription> {

	private String level_of_evidence;
	private BigDecimal level_of_evidence_score;
	private String level_of_evidence_source;
	private String level_of_evidence_text;
	private String description;
	private String biomarker;
	private BiomarkerDataTypeEnum biomarker_type;
	private String type;

	private List<String> tags;

	public WDB_BiomarkerDescription(UUID id, UUID origin_id, UUID parent_id,
			Integer origin_id_readable,
			String biomarker, List<String> tags, String description, String level_of_evidence,
			BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text,
			String knowledgebase,
			List<WDB_Reference> references, String user, WDBStateEnum state,
			BiomarkerDataTypeEnum biomarker_type, String type, String source, String comment,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		this.id = id;
		this.tags = tags;
		this.origin_id = origin_id;
		this.parent_id = parent_id;
		this.origin_id_readable = origin_id_readable;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.description = description;
		this.knowledgebase = knowledgebase;
		this.references = references;
		this.user = user;
		this.state = state;
		this.biomarker = biomarker;
		this.biomarker_type = biomarker_type;
		this.type = type;
		this.source = source;
		this.date = date;
		this.comment = comment;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_BiomarkerDescription(UUID id, UUID origin_id, UUID parent_id,
			Integer origin_id_readable,
			String biomarker, List<String> tags, String description, String level_of_evidence,
			String level_of_evidence_source,
			String knowledgebase,
			List<WDB_Reference> references, String user, WDBStateEnum state,
			BiomarkerDataTypeEnum biomarker_type, String type, String source, String comment,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		this.id = id;
		this.origin_id = origin_id;
		this.parent_id = parent_id;
		this.origin_id_readable = origin_id_readable;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_source = level_of_evidence_source;
		this.tags = tags;
		this.description = description;
		this.knowledgebase = knowledgebase;
		this.references = references;
		this.user = user;
		this.state = state;
		this.biomarker = biomarker;
		this.biomarker_type = biomarker_type;
		this.type = type;
		this.source = source;
		this.date = date;
		this.comment = comment;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_BiomarkerDescription(String biomarker, List<String> tags, String description,
			String level_of_evidence, BigDecimal level_of_evidence_score,
			String level_of_evidence_source, String level_of_evidence_text, String knowledgebase,
			List<WDB_Reference> references, String user, WDBStateEnum state,
			BiomarkerDataTypeEnum biomarker_type, String type, String source, String comment,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				WDB_BiomarkerDescription.class + biomarker + description + LocalDateTime.now()
						+ new Random().nextFloat());
		this.id = newId;
		this.origin_id = newId;
		this.tags = tags;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.description = description;
		this.knowledgebase = knowledgebase;
		this.references = references;
		this.user = user;
		this.state = state;
		this.biomarker = biomarker;
		this.biomarker_type = biomarker_type;
		this.type = type;
		this.source = source;
		this.comment = comment;
		this.date = date;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_BiomarkerDescription() {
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
		setTags(Arrays.stream(tags).collect(Collectors.toList()));
	}

	public String getTagsAsString() {
		return getTags().stream().map(String::toString).collect(Collectors.joining(", "));
	}

	public float getLevelOfEvidenceScoreFloat() {
		return level_of_evidence_score != null ? level_of_evidence_score.floatValue() : 0.0F;
	}

	@Override
	public int hashCode() {
		int ref_hash =
				references != null ? references.stream().map(Object::hashCode).collect(Collectors.toList())
						.stream().mapToInt(Integer::intValue).sum() : 0;
		return Objects
				.hash(id, origin_id, parent_id, origin_id_readable, level_of_evidence, description,
						knowledgebase,
						ref_hash, user, state, biomarker,
						biomarker_type, type, source, getTags(), creator, creation_date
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
			WDB_BiomarkerDescription s = (WDB_BiomarkerDescription) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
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

	public BigDecimal getLevel_of_evidence_score() {
		return level_of_evidence_score;
	}

	public void setLevel_of_evidence_score(BigDecimal level_of_evidence_score) {
		this.level_of_evidence_score = level_of_evidence_score;
	}

	@Deprecated
	public WDB_BiomarkerDescription getCopy() {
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
		return new WDB_BiomarkerDescription(newId, newId, this.id, null, this.biomarker,
				this.tags, description,
				level_of_evidence, level_of_evidence_score, level_of_evidence_source,
				level_of_evidence_text, knowledgebase, references, user,
				WDBStateEnum.PENDING,
				biomarker_type, type,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				this.comment, LocalDateTime.now(), null, LocalDateTime.now(), null, false);
	}

	public WDB_BiomarkerDescription getCopy(String user, String knowledgebase) {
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
		WDB_BiomarkerDescription de = new WDB_BiomarkerDescription(newId, newId, this.id, null,
				biomarker, this.tags,
				description,
				level_of_evidence, level_of_evidence_score, level_of_evidence_source,
				level_of_evidence_text, knowledgebase, references, user,
				WDBStateEnum.PENDING,
				biomarker_type, type,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				this.comment, LocalDateTime.now(), user, LocalDateTime.now(), null, false);
		de.setEdited(true);
		return de;
	}

	public WDB_BiomarkerDescription getNewVersion(String user, String knowledgebase) {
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
		return new WDB_BiomarkerDescription(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				this.biomarker, this.tags, this.description,
				this.level_of_evidence, this.level_of_evidence_score, this.level_of_evidence_source,
				this.level_of_evidence_text, knowledgebase, references, user, this.state,
				this.biomarker_type, this.type, this.source, this.comment, LocalDateTime.now(),
				this.creator,
				this.creation_date, this.review_date, this.revision_flag);
	}

	public WDB_BiomarkerDescription getNewVersionForReview(String user, String knowledgebase) {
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
		return new WDB_BiomarkerDescription(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				this.biomarker, this.tags, this.description,
				this.level_of_evidence, this.level_of_evidence_score, this.level_of_evidence_source,
				this.level_of_evidence_text, knowledgebase, references, user, this.state,
				this.biomarker_type, this.type, this.source, this.comment, LocalDateTime.now(),
				this.creator,
				this.creation_date, LocalDateTime.now(), this.revision_flag);
	}

	public WDB_BiomarkerDescription getNewVersion() {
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
		return new WDB_BiomarkerDescription(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				this.biomarker, this.tags, this.description,
				this.level_of_evidence, this.level_of_evidence_score, this.level_of_evidence_source,
				this.level_of_evidence_text, this.knowledgebase, references, this.user, this.state,
				this.biomarker_type, this.type, this.source, this.comment, LocalDateTime.now(),
				this.creator,
				this.creation_date, this.review_date, this.revision_flag);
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

	public String getLevel_of_evidence() {
		return level_of_evidence;
	}

	public void setLevel_of_evidence(String level_of_evidence) {
		this.level_of_evidence = level_of_evidence;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getBiomarker() {
		return biomarker;
	}

	public void setBiomarker(String biomarker) {
		this.biomarker = biomarker;
	}

	public BiomarkerDataTypeEnum getBiomarker_type() {
		return biomarker_type;
	}

	public void setBiomarker_type(BiomarkerDataTypeEnum biomarker_type) {
		this.biomarker_type = biomarker_type;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public int compareTo(WDB_BiomarkerDescription other) {
		if (this.getDescription() == null && other.getDescription() == null) {
			return 0;
		} else if (this.getDescription() == null && other.getDescription() != null) {
			return -1;
		} else if (this.getDescription() != null && other.getDescription() == null) {
			return 1;
		} else if (this.getDescription() != null && other.getDescription() != null) {
			return this.getDescription().compareTo(other.getDescription());
		} else {
			return -2;
		}
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		WDB_BiomarkerDescription clone = (WDB_BiomarkerDescription) super.clone();

		List<WDB_Reference> references = new ArrayList<>();
		for (WDB_Reference reference : this.references) {
			references.add(reference.clone());
		}
		clone.setReferences(references);

		return clone;
	}
}
