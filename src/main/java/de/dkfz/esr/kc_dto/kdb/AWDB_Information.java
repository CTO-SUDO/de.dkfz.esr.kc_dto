package de.dkfz.esr.kc_dto.kdb;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public abstract class AWDB_Information extends GsonClass implements Serializable, IWDB_Information {

	protected UUID id;
	protected UUID origin_id;
	protected UUID parent_id;

	protected Integer origin_id_readable;

	protected String knowledgebase;
	protected String user;
	protected String comment;
	protected WDBStateEnum state;
	protected String source;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	protected LocalDateTime date;
	protected String creator;
	protected LocalDateTime creation_date;
	protected LocalDateTime review_date;
	protected boolean revision_flag;
	protected transient boolean newVersion;

	protected transient boolean edited;

	public AWDB_Information() {
	}

	public AWDB_Information(UUID id, UUID origin_id, UUID parent_id, Integer origin_id_readable,
			String knowledgebase, String user, String comment, WDBStateEnum state, String source,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		this.id = id;
		this.origin_id = origin_id;
		this.parent_id = parent_id;
		this.origin_id_readable = origin_id_readable;
		this.knowledgebase = knowledgebase;
		this.user = user;
		this.comment = comment;
		this.state = state;
		this.source = source;
		this.date = date;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public AWDB_Information(String new_id_parameter,
			String knowledgebase, String user, String comment, WDBStateEnum state, String source,
			LocalDateTime date, String creator, LocalDateTime creation_date, LocalDateTime review_date,
			boolean revision_flag) {
		UUID newId = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				new_id_parameter + LocalDateTime.now()
						+ new Random().nextFloat());
		this.id = newId;
		this.origin_id = newId;
		this.parent_id = null;
		this.origin_id_readable = null;
		this.knowledgebase = knowledgebase;
		this.user = user;
		this.comment = comment;
		this.state = state;
		this.source = source;
		this.date = date;
		this.creator = creator;
		this.creation_date = creation_date;
		this.review_date = review_date;
		this.revision_flag = revision_flag;
	}

	public boolean isEdited() {
		return edited;
	}

	public void setEdited(boolean edited) {
		this.edited = edited;
	}

	public boolean isNewVersion() {
		return newVersion;
	}

	public void setNewVersion(boolean newVersion) {
		this.newVersion = newVersion;
	}

	public UUID getOrigin_id() {
		return origin_id;
	}

	public void setOrigin_id(UUID origin_id) {
		this.origin_id = origin_id;
	}

	public UUID getParent_id() {
		return parent_id;
	}

	public void setParent_id(UUID parent_id) {
		this.parent_id = parent_id;
	}

	public Integer getOrigin_id_readable() {
		return origin_id_readable;
	}

	public void setOrigin_id_readable(Integer origin_id_readable) {
		this.origin_id_readable = origin_id_readable;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public WDBStateEnum getState() {
		return state;
	}

	public void setState(WDBStateEnum state) {
		this.state = state;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getCreator() {
		return creator;
	}

	public void setCreator(String creator) {
		this.creator = creator;
	}

	public LocalDateTime getCreation_date() {
		return creation_date;
	}

	public void setCreation_date(LocalDateTime creation_date) {
		this.creation_date = creation_date;
	}

	public LocalDateTime getReview_date() {
		return review_date;
	}

	public void setReview_date(LocalDateTime review_date) {
		this.review_date = review_date;
	}

	public boolean isRevision_flag() {
		return revision_flag;
	}

	public void setRevision_flag(boolean revision_flag) {
		this.revision_flag = revision_flag;
	}

	public String getKnowledgebase() {
		return knowledgebase;
	}

	public void setKnowledgebase(String knowledgebase) {
		this.knowledgebase = knowledgebase;
	}

	public String getKnowledgebaseWithPriority(List<String> custom_databases) {
		String kb = knowledgebase;
		return knowledgebase != null && custom_databases.contains(knowledgebase)
				? knowledgebase.replace(knowledgebase, "00_" + kb) : knowledgebase;
	}

	public boolean editable(String user) {
		if (user == null || this.user == null || state == null) {
			return false;
		} else {
			return this.user.equals(user) && state == WDBStateEnum.PENDING;
		}
	}

}
