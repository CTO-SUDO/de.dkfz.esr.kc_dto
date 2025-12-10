package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;

public class PharmGKBOverview {

	private int clinical_annotations;
	private int variants;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public PharmGKBOverview() {
	}

	public PharmGKBOverview(int clinical_annotations, int variants, LocalDateTime date) {
		this.clinical_annotations = clinical_annotations;
		this.variants = variants;
		this.date = date;
	}

	public int getClinical_annotations() {
		return clinical_annotations;
	}

	public void setClinical_annotations(int clinical_annotations) {
		this.clinical_annotations = clinical_annotations;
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
