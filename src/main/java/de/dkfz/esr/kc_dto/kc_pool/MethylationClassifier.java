package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.math.BigDecimal;

public class MethylationClassifier extends GsonClass implements Comparable<MethylationClassifier> {

	private String sample_id;
	private String prediction;
	private String description;
	private String diagnosis;
	private String type;
	private String version;
	private BigDecimal cut_off;
	private BigDecimal probability;

	public MethylationClassifier() {
	}

	public MethylationClassifier(String sample_id, String prediction, String description,
			String diagnosis,
			BigDecimal probability, String type, String version, BigDecimal cut_off) {
		this.sample_id = sample_id;
		this.prediction = prediction;
		this.description = description;
		this.diagnosis = diagnosis;
		this.probability = probability;
		this.version = version;
		this.type = type;
		this.cut_off = cut_off;
	}

	public String getSample_id() {
		return sample_id;
	}

	public void setSample_id(String sample_id) {
		this.sample_id = sample_id;
	}

	public BigDecimal getCut_off() {
		return cut_off;
	}

	public void setCut_off(BigDecimal cut_off) {
		this.cut_off = cut_off;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getPrediction() {
		return prediction;
	}

	public void setPrediction(String prediction) {
		this.prediction = prediction;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public BigDecimal getProbability() {
		return probability;
	}

	public void setProbability(BigDecimal probability) {
		this.probability = probability;
	}

	@Override
	public int compareTo(MethylationClassifier o) {
		if (getProbability() == null || o.getProbability() == null) {
			return 0;
		}
		return getProbability().compareTo(o.getProbability());
	}
}
