package de.dkfz.esr.kc_dto.biomarker;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ClinicalParameter extends GsonClass implements IBiomarkerType,
		Comparable<ClinicalParameter> {

	private UUID id;
	private String pid;
	private String sample;
	private String type;
	private String value;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public ClinicalParameter(UUID id, String pid, String sample, String type, String value,
			LocalDateTime documentation_date, LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.type = type;
		this.value = value;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
	}

	public boolean isTypeMatching(List<String> types) {
		return types.contains(getType());
	}

	public ClinicalParameter() {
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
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
		return getType() != null && !getType().isEmpty() ?
				getType() + ": " + getValue() : getValue();
	}

	@Override
	public int compareTo(ClinicalParameter o) {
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
