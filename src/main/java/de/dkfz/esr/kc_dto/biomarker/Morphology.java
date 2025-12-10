package de.dkfz.esr.kc_dto.biomarker;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Morphology extends GsonClass implements IBiomarkerType, Comparable<Morphology> {

	private UUID id;
	private String pid;
	private String sample;
	private String morphology_type;
	private String morphology_value;

	public Morphology(UUID id, String pid, String sample, String morphology_value,
			String morphology_type, String tumor_content,
			String grading, LocalDateTime documentation_date, LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.morphology_value = morphology_value;
		this.morphology_type = morphology_type;
		this.tumor_content = tumor_content;
		this.grading = grading;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
	}

	public String getMorphology_type() {
		return morphology_type;
	}

	public void setMorphology_type(String morphology_type) {
		this.morphology_type = morphology_type;
	}

	public String getMorphology_value() {
		return morphology_value;
	}

	private String tumor_content;
	private String grading;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public void setMorphology_value(String morphology_value) {
		this.morphology_value = morphology_value;
	}

	public Morphology() {
	}

	public boolean isTypeMatching(List<String> types) {
		return types.contains(getMorphology_type());
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getSample() {
		return sample != null ? sample : "";
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getTumor_content() {
		return tumor_content;
	}

	public void setTumor_content(String tumor_content) {
		this.tumor_content = tumor_content;
	}

	public String getGrading() {
		return grading;
	}

	public void setGrading(String grading) {
		this.grading = grading;
	}

	public LocalDateTime getDocumentation_date() {
		return documentation_date;
	}

	public void setDocumentation_date(LocalDateTime documentation_date) {
		this.documentation_date = documentation_date;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	public String getName() {
		// <type>: <value> (<tumor_content>/<grading>)
		return (getMorphology_type() != null && !getMorphology_type().isEmpty()
				&& !getMorphology_type().startsWith("ICD") ? getMorphology_type() + ": " : "")
				+ getMorphology_value()
				+ ((getTumor_content() != null && !getTumor_content().isEmpty()) ||
				(getGrading() != null && !getGrading().isEmpty()) ? " (" : "")
				+ (getTumor_content() != null && !getTumor_content().isEmpty() ? getTumor_content() : "")
				+ (getTumor_content() != null && !getTumor_content().isEmpty() &&
				getGrading() != null && !getGrading().isEmpty() ? "/" : "")
				+ (getGrading() != null && !getGrading().isEmpty() ? getGrading() : "")
				+ ((getTumor_content() != null && !getTumor_content().isEmpty()) ||
				(getGrading() != null && !getGrading().isEmpty()) ? ")" : "");
	}

	@Override
	public int compareTo(Morphology o) {
		LocalDateTime ownDate =
				getDocumentation_date() != null ? getDocumentation_date() : getEntry_date();
		LocalDateTime extDate =
				o.getDocumentation_date() != null ? o.getDocumentation_date() : o.getEntry_date();
		if (ownDate == null || extDate == null
		) {
			return 0;
		}
		return ownDate.compareTo(extDate);
	}
}
