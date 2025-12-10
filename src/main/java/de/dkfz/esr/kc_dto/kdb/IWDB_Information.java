package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface IWDB_Information {

	boolean isEdited();

	void setEdited(boolean edited);

	boolean isNewVersion();

	void setNewVersion(boolean newVersion);

	UUID getOrigin_id();

	void setOrigin_id(UUID origin_id);

	UUID getParent_id();

	void setParent_id(UUID parent_id);

	Integer getOrigin_id_readable();

	void setOrigin_id_readable(Integer origin_id_readable);

	LocalDateTime getDate();

	void setDate(LocalDateTime date);

	String getSource();

	void setSource(String source);

	String getUser();

	void setUser(String user);

	String getComment();

	void setComment(String comment);

	WDBStateEnum getState();

	void setState(WDBStateEnum state);

	UUID getId();

	void setId(UUID id);

	String getCreator();

	void setCreator(String creator);

	LocalDateTime getCreation_date();

	void setCreation_date(LocalDateTime creation_date);

	LocalDateTime getReview_date();

	void setReview_date(LocalDateTime review_date);

	boolean isRevision_flag();

	void setRevision_flag(boolean revision_flag);

	String getKnowledgebase();

	void setKnowledgebase(String knowledgebase);

	String getKnowledgebaseWithPriority(List<String> custom_databases);

	boolean editable(String user);
}
