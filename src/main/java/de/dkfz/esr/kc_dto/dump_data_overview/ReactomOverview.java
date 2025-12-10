package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.io.Serializable;
import java.time.LocalDateTime;

public class ReactomOverview extends GsonClass implements Serializable {

	private Integer genes;
	private Integer pathways;
	private Integer all_entries;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public ReactomOverview() {
	}

	public ReactomOverview(Integer genes, Integer pathways, Integer all_entries, LocalDateTime date) {
		this.genes = genes;
		this.pathways = pathways;
		this.all_entries = all_entries;
		this.date = date;
	}

	public Integer getGenes() {
		return genes;
	}

	public void setGenes(Integer genes) {
		this.genes = genes;
	}

	public Integer getPathways() {
		return pathways;
	}

	public void setPathways(Integer pathways) {
		this.pathways = pathways;
	}

	public Integer getAll_entries() {
		return all_entries;
	}

	public void setAll_entries(Integer all_entries) {
		this.all_entries = all_entries;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}


}
