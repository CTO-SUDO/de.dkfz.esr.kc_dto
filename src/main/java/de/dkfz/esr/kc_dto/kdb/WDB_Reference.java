package de.dkfz.esr.kc_dto.kdb;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.WDBStateEnum;
import de.dkfz.esr.kc_dto.kc_pool.EvidenceLevel;
import de.dkfz.esr.kc_dto.utility.UUIDv5Generator;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;

public class WDB_Reference extends GsonClass implements Serializable, Cloneable,
		Comparable<WDB_Reference> {

	private UUID id;
	private String reference;
	private String source;
	private String knowledgebase;
	private String title;
	private String authors;
	private String journal;
	private String publicationdate;
	private String url;

	private String level_of_evidence;
	private BigDecimal level_of_evidence_score;
	private String level_of_evidence_source;
	private String level_of_evidence_text;

	private String comment;
	private WDBStateEnum state;
	private String user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	private transient boolean edited;

	public WDB_Reference(UUID id, String reference, String source,
			String knowledgebase, String title, String authors, String journal,
			String publicationdate, String url, String level_of_evidence,
			BigDecimal level_of_evidence_score, String level_of_evidence_source,
			String level_of_evidence_text, String comment, WDBStateEnum state, String user,
			LocalDateTime date) {
		this.id = id;
		this.reference = reference;
		this.source = source;
		this.knowledgebase = knowledgebase;
		this.title = title;
		this.authors = authors;
		this.journal = journal;
		this.publicationdate = publicationdate;
		this.url = url;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.comment = comment;
		this.state = state;
		this.user = user;
		this.date = date;
		this.edited = false;
	}

	public WDB_Reference(UUID id, String reference, String source,
			String knowledgebase, String title, String authors, String journal,
			String publicationdate, String url, String level_of_evidence, String level_of_evidence_source,
			String comment, WDBStateEnum state, String user,
			LocalDateTime date) {
		this.id = id;
		this.reference = reference;
		this.source = source;
		this.knowledgebase = knowledgebase;
		this.title = title;
		this.authors = authors;
		this.journal = journal;
		this.publicationdate = publicationdate;
		this.url = url;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_source = level_of_evidence_source;
		this.comment = comment;
		this.state = state;
		this.user = user;
		this.date = date;
		this.edited = false;
	}

	public WDB_Reference(String reference, String source,
			String knowledgebase, String title, String authors, String journal,
			String publicationdate, String url, String level_of_evidence,
			BigDecimal level_of_evidence_score, String level_of_evidence_source,
			String level_of_evidence_text, String comment, WDBStateEnum state, String user,
			LocalDateTime date) {
		this.id = UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
				WDB_Reference.class.toString() + new Random().nextFloat() + LocalDateTime.now()
						+ knowledgebase + reference + source + title + user);
		this.reference = reference;
		this.source = source;
		this.knowledgebase = knowledgebase;
		this.title = title;
		this.authors = authors;
		this.journal = journal;
		this.publicationdate = publicationdate;
		this.url = url;
		this.level_of_evidence = level_of_evidence;
		this.level_of_evidence_score = level_of_evidence_score;
		this.level_of_evidence_source = level_of_evidence_source;
		this.level_of_evidence_text = level_of_evidence_text;
		this.comment = comment;
		this.state = state;
		this.user = user;
		this.date = date;
		this.edited = false;
	}

	public WDB_Reference() {
		this.edited = false;
	}

	public boolean isEdited() {
		return edited;
	}

	public void setEdited(boolean edited) {
		this.edited = edited;
	}

	public boolean editable(String user) {
		if (user == null || this.user == null || state == null) {
			return false;
		} else {
			return this.user.equals(user) && state == WDBStateEnum.PENDING;
		}
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(id, reference, source, knowledgebase, title, authors, journal,
						publicationdate, url, level_of_evidence, comment, state, user
				);
	}

	public boolean isNotEmpty() {
		return StringUtils.isNotBlank(knowledgebase) || StringUtils.isNotBlank(reference) ||
				StringUtils.isNotBlank(source) || StringUtils.isNotBlank(title) ||
				StringUtils.isNotBlank(authors) || StringUtils.isNotBlank(journal) ||
				StringUtils.isNotBlank(publicationdate) || StringUtils.isNotBlank(url) ||
				StringUtils.isNotBlank(level_of_evidence) ||
				StringUtils.isNotBlank(comment);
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

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getReference() {

		return reference != null ? reference : "";
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getSource() {
		return source != null ? source : "";
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getKnowledgebase() {
		return knowledgebase;
	}

	public void setKnowledgebase(String knowledgebase) {
		this.knowledgebase = knowledgebase;
	}

	public String getTitle() {
		return title != null ? title : "";
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthors() {
		return authors != null ? authors : "";
	}

	public void setAuthors(String authors) {
		this.authors = authors;
	}

	public String getJournal() {
		return journal != null ? journal : "";
	}

	public void setJournal(String journal) {
		this.journal = journal;
	}

	public String getPublicationdate() {
		return publicationdate;
	}

	public void setPublicationdate(String publicationdate) {
		this.publicationdate = publicationdate;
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
			WDB_Reference s = (WDB_Reference) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	public String getHeaderName() {
		return (this.title == null || this.title.isEmpty())
				? (this.reference != null ? this.reference : "New reference")
				: this.title;
	}

	@Override
	public int compareTo(WDB_Reference other) {
		return this.getDate() != null ? this.getDate().compareTo(other.getDate()) : 0;
	}

	@Override
	public WDB_Reference clone() throws CloneNotSupportedException {
		return (WDB_Reference) super.clone();
	}
}
