package de.dkfz.esr.kc_dto.biomarker;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Diagnosis extends GsonClass implements IBiomarkerType, Comparable<Diagnosis> {

	private UUID id;
	private String pid;
	private String sample;
	private String diagnosis_value;
	private String diagnosis_type;

	public Diagnosis(UUID id, String pid, String sample, String diagnosis_value,
			String diagnosis_type, String entity,
			LocalDateTime documentation_date, LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.diagnosis_value = diagnosis_value;
		this.diagnosis_type = diagnosis_type;
		this.entity = entity;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
	}

	public String getDiagnosis_type() {
		return diagnosis_type;
	}

	public boolean isTypeMatching(List<String> types) {
		return types.contains(getDiagnosis_type());
	}

	private String entity;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public void setDiagnosis_type(String diagnosis_type) {
		this.diagnosis_type = diagnosis_type;
	}

	public Diagnosis() {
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

	public String getDiagnosis_value() {
		return diagnosis_value;
	}

	public void setDiagnosis_value(String diagnosis_value) {
		this.diagnosis_value = diagnosis_value;
	}

	public String getEntity() {
		return entity;
	}

	public void setEntity(String entity) {
		this.entity = entity;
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
		// <type>: <value> (<entity>)
		return (getDiagnosis_type() != null && !getDiagnosis_type().isEmpty()
				&& !getDiagnosis_type().startsWith("ICD") ? getDiagnosis_type() + ": " : "")
				+ getDiagnosis_value()
				+ (getEntity() != null && !getEntity().isEmpty() ? " (" + getEntity() + ")" : "");
	}

	@Override
	public int compareTo(Diagnosis o) {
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
