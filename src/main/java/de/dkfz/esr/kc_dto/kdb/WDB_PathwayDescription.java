package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class WDB_PathwayDescription extends AWDB_Information implements Cloneable,
		Comparable<WDB_PathwayDescription> {


	private String pathway;
	private String description;
	private String gene;
	private String url;

	public WDB_PathwayDescription(UUID id, UUID origin_id, UUID parent_id, Integer origin_id_readable,
			String pathway, String description, String gene, String url, String knowledgebase,
			String user,
			String comment, WDBStateEnum state, String source, LocalDateTime date, String creator,
			LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		this.id = id;
		this.origin_id = origin_id;
		this.parent_id = parent_id;
		this.origin_id_readable = origin_id_readable;
		this.pathway = pathway;
		this.description = description;
		this.gene = gene;
		this.knowledgebase = knowledgebase;
		this.user = user;
		this.url = url;
		this.comment = comment;
		this.state = state;
		this.source = source;
		this.date = date;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_PathwayDescription(
			String pathway, String description, String gene, String url, String knowledgebase,
			String user,
			String comment, WDBStateEnum state, String source, LocalDateTime date,
			String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				WDB_PathwayDescription.class + pathway + description + LocalDateTime.now()
						+ new Random().nextFloat());
		this.id = newId;
		this.origin_id = newId;
		this.pathway = pathway;
		this.description = description;
		this.gene = gene;
		this.knowledgebase = knowledgebase;
		this.user = user;
		this.url = url;
		this.comment = comment;
		this.state = state;
		this.source = source;
		this.date = date;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_PathwayDescription(UUID id, String description,
			String knowledgebase, String user, String url, String comment,
			WDBStateEnum state, String gene, String pathway, String source,
			String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		if (id == null) {
			this.id = UUID.nameUUIDFromBytes(
					(WDB_PathwayDescription.class.toString() + new Random().nextFloat() + LocalDateTime.now()
							+ description
							+ knowledgebase).getBytes());
		} else {
			this.id = id;
		}
		this.description = description;
		this.knowledgebase = knowledgebase;
		this.user = user;
		this.url = url;
		this.comment = comment;
		this.state = state;
		this.gene = gene;
		this.pathway = pathway;
		this.source = source;
		this.edited = false;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public WDB_PathwayDescription() {
		this.edited = false;
	}

	public WDB_PathwayDescription getCopy(String user, String knowledgebase) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now());
		WDB_PathwayDescription pd = new WDB_PathwayDescription(newId, newId, this.id, null,
				this.pathway,
				this.description, this.gene, this.url, knowledgebase, user, this.comment,
				WDBStateEnum.PENDING,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				LocalDateTime.now(), user, LocalDateTime.now(), null, false);
		pd.setEdited(true);
		return pd;
	}

	public WDB_PathwayDescription getNewVersion(String user, String knowledgebase) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now() + this.origin_id_readable);
		return new WDB_PathwayDescription(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				this.pathway, this.description, this.gene, this.url, knowledgebase, user,
				this.comment, this.state,
				(this.source == null || this.source.isEmpty()) ? this.source : this.knowledgebase,
				LocalDateTime.now(), this.creator,
				this.creation_date, this.review_date, this.revision_flag);
	}

	public WDB_PathwayDescription getNewVersionForReview(String user, String knowledgebase) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now() + this.origin_id_readable);
		return new WDB_PathwayDescription(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				this.pathway, this.description, this.gene, this.url, knowledgebase, user,
				this.comment, this.state,
				(this.source == null || this.source.isEmpty()) ? this.source : this.knowledgebase,
				LocalDateTime.now(), this.creator,
				this.creation_date, LocalDateTime.now(), this.revision_flag);
	}

	@Deprecated
	public WDB_PathwayDescription getCopy() {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now());
		return new WDB_PathwayDescription(newId, newId, this.id, null, this.pathway,
				this.description, this.gene, this.url, this.knowledgebase, this.user, this.comment,
				WDBStateEnum.PENDING,
				"Copied from " + this.knowledgebase + " (" + this.date.toLocalDate().toString() + ")",
				LocalDateTime.now(), null, LocalDateTime.now(), null, false);
	}

	public WDB_PathwayDescription getNewVersion() {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				this.id.toString() + LocalDateTime.now() + this.origin_id_readable);
		return new WDB_PathwayDescription(newId, this.origin_id, this.parent_id,
				this.origin_id_readable,
				this.pathway, this.description, this.gene, this.url, this.knowledgebase, this.user,
				this.comment, this.state, this.source, LocalDateTime.now(), this.creator,
				this.creation_date, this.review_date, this.revision_flag);
	}


	@Override
	public int hashCode() {
		return Objects
				.hash(id, origin_id, parent_id, origin_id_readable, description, knowledgebase, pathway,
						user, state,
						gene, source, creator, creation_date);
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
			WDB_PathwayDescription s = (WDB_PathwayDescription) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}


	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getPathway() {
		return pathway;
	}

	public void setPathway(String pathway) {
		this.pathway = pathway;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDescription() {
		return description != null ? description : "";
	}

	public void setDescription(String description) {
		this.description = description;
	}


	@Override
	public int compareTo(WDB_PathwayDescription other) {
		return this.getDescription().compareTo(other.getDescription());
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}
