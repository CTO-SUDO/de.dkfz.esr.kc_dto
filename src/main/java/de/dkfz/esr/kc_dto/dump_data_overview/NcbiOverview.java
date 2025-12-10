package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.io.Serializable;
import java.time.LocalDateTime;

public class NcbiOverview extends GsonClass implements Serializable {

	private int genes;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public NcbiOverview() {
	}

	public NcbiOverview(int genes,
			LocalDateTime date) {
		this.genes = genes;
		this.date = date;
	}

	public int getGenes() {
		return genes;
	}

	public void setGenes(int genes) {
		this.genes = genes;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

}

