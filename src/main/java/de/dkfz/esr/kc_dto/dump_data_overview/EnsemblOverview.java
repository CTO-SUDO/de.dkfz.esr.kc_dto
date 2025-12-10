package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.io.Serializable;
import java.time.LocalDateTime;

public class EnsemblOverview extends GsonClass implements Serializable {

	private Integer genes;
	private Integer transcripts;
	private Integer all_entries;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public EnsemblOverview(Integer genes, Integer transcripts, Integer all_entries,
			LocalDateTime date) {
		this.genes = genes;
		this.transcripts = transcripts;
		this.all_entries = all_entries;
		this.date = date;
	}

	private EnsemblOverview() {
	}

	public Integer getGenes() {
		return genes;
	}

	public void setGenes(Integer genes) {
		this.genes = genes;
	}

	public Integer getTranscripts() {
		return transcripts;
	}

	public void setTranscripts(Integer transcripts) {
		this.transcripts = transcripts;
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
