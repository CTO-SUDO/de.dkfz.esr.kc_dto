package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.KnowledgeBaseEnum;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DumpOverview extends GsonClass {

	private KnowledgeBaseEnum knowledgebase;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	private Integer count;

	public DumpOverview(KnowledgeBaseEnum knowledgebase, LocalDateTime date, Integer count) {
		this.knowledgebase = knowledgebase;
		this.date = date;
		this.count = count;
	}

	public DumpOverview() {
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public KnowledgeBaseEnum getKnowledgebase() {
		return knowledgebase;
	}

	public void setKnowledgebase(KnowledgeBaseEnum knowledgebase) {
		this.knowledgebase = knowledgebase;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getDateFormatted() {
		return this.date != null ? this.date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")) : "";
	}
}
