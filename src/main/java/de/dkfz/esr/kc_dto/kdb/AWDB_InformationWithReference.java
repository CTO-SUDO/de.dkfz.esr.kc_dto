package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.kc_pool.EvidenceLevel;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public abstract class AWDB_InformationWithReference extends AWDB_Information implements
		Serializable, IWDB_InformationWithReference {

	protected List<WDB_Reference> references;

	public AWDB_InformationWithReference() {
		super();
	}

	public AWDB_InformationWithReference(UUID id, UUID origin_id,
			UUID parent_id, Integer origin_id_readable, String knowledgebase, String user,
			String comment, WDBStateEnum state, String source,
			LocalDateTime date, String creator, LocalDateTime creation_date,
			LocalDateTime review_date, boolean revision_flag, List<WDB_Reference> references) {
		super(id, origin_id, parent_id, origin_id_readable, knowledgebase, user, comment, state, source,
				date, creator, creation_date, review_date, revision_flag);
		this.references = references;
	}

	public AWDB_InformationWithReference(String new_id_parameter, String knowledgebase, String user,
			String comment, WDBStateEnum state, String source,
			LocalDateTime date, String creator, LocalDateTime creation_date,
			LocalDateTime review_date, boolean revision_flag, List<WDB_Reference> references) {
		super(new_id_parameter, knowledgebase, user, comment, state, source,
				date, creator, creation_date, review_date, revision_flag);
		this.references = references;
	}

	public EvidenceLevel getHighestEvidenceLevelFromReferences() {
		List<EvidenceLevel> level = new ArrayList<>();
		if (references != null) {
			level = references.stream().map(WDB_Reference::getSimpleEvidenceLevel)
					.filter(el -> !el.getEvidence_level().equals("Select an evidence level"))
					.collect(
							Collectors.toList());
		}
		if (!level.isEmpty()) {
			level.sort(Collections.reverseOrder());
			return level.get(0);
		} else {
			return new EvidenceLevel("", BigDecimal.valueOf(-1000.0), "",
					"");
		}
	}

	public String getReferencesString() {
		return references != null ? references.stream().map(WDB_Reference::getReference)
				.collect(Collectors.joining(", ")) : "";
	}

	public List<WDB_Reference> getReferences() {
		if (references == null) {
			references = new ArrayList<>();
		}
		references.sort(null);
		return references;
	}

	public void setReferences(List<WDB_Reference> references) {
		this.references = references;
	}
}
