package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.io.Serializable;
import java.time.LocalDateTime;

public class CivicOverview extends GsonClass implements Serializable {

	private int evidences;
	private int genes;
	private int variants;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public CivicOverview() {
	}

	public CivicOverview(int evidences, int genes, int variants, LocalDateTime date) {
		this.evidences = evidences;
		this.genes = genes;
		this.variants = variants;
		this.date = date;
	}

	public int getEvidences() {
		return evidences;
	}

	public void setEvidences(int evidences) {
		this.evidences = evidences;
	}

	public int getGenes() {
		return genes;
	}

	public void setGenes(int genes) {
		this.genes = genes;
	}

	public int getVariants() {
		return variants;
	}

	public void setVariants(int variants) {
		this.variants = variants;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}


}

