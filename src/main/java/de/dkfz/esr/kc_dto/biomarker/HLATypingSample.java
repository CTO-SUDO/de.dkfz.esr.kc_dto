package de.dkfz.esr.kc_dto.biomarker;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;

public class HLATypingSample extends GsonClass implements IBiomarkerType {

	private Boolean warning;
	private UUID id;
	private String pid;
	private String sample;

	public String getSample() {
		return sample;
	}

	public String getName() {
		return "HLA-Typing";
	}

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;
	private TreeMap<String, List<String>> hla_samples;

	public HLATypingSample(Boolean warning, UUID id, String pid, String sample,
			LocalDateTime documentation_date, LocalDateTime entry_date,
			TreeMap<String, List<String>> hla_samples) {
		this.warning = warning;
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
		this.hla_samples = hla_samples;
	}

	public HLATypingSample() {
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

	public TreeMap<String, List<String>> getHla_samples() {
		if (hla_samples == null) {
			hla_samples = new TreeMap<>();
		}
		return hla_samples;
	}

	public void setHla_samples(
			TreeMap<String, List<String>> hla_samples) {
		this.hla_samples = hla_samples;
	}

	public Boolean getWarning() {
		return warning != null ? warning : false;
	}

	public void setWarning(Boolean warning) {
		this.warning = warning;
	}

	public List<String> getSamples() {
		List<String> samples = getHla_samples() != null ? new ArrayList<>(getHla_samples().keySet())
				: new ArrayList<>();
		samples.sort(null);
		return samples;
	}

	public List<String> getValuesBySample(String hla_sample) {
		List<String> values = hla_sample != null && !hla_sample.isEmpty() && getHla_samples() != null
				? getHla_samples().get(hla_sample)
				: new ArrayList<>();
		values.sort(null);
		return values;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

}
