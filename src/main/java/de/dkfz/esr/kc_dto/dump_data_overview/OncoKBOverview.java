package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.io.Serializable;
import java.time.LocalDateTime;

public class OncoKBOverview extends GsonClass implements Serializable {

	private int effects;
	private int genes;
	private int drugs;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public OncoKBOverview() {
	}

	public OncoKBOverview(int effects, int genes, int drugs, LocalDateTime date) {
		this.effects = effects;
		this.genes = genes;
		this.drugs = drugs;
		this.date = date;
	}

	public int getEffects() {
		return effects;
	}

	public void setEffects(int effects) {
		this.effects = effects;
	}

	public int getGenes() {
		return genes;
	}

	public void setGenes(int genes) {
		this.genes = genes;
	}

	public int getDrugs() {
		return drugs;
	}

	public void setDrugs(int drugs) {
		this.drugs = drugs;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}


}

