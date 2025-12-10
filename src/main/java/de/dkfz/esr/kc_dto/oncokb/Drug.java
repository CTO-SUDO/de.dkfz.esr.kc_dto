package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class Drug extends GsonClass {

	private String drugName;
	private String ncitCode;
	private String uuid;
	private List<String> synonyms;

	public Drug() {
	}

	public Drug(String drugName, String ncitCode, String uuid,
			List<String> synonyms) {
		this.drugName = drugName;
		this.ncitCode = ncitCode;
		this.uuid = uuid;
		this.synonyms = synonyms;
	}

	public String getDrugName() {
		return drugName;
	}

	public void setDrugName(String drugName) {
		this.drugName = drugName;
	}

	public String getNcitCode() {
		return ncitCode;
	}

	public void setNcitCode(String ncitCode) {
		this.ncitCode = ncitCode;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public List<String> getSynonyms() {
		return synonyms;
	}

	public void setSynonyms(List<String> synonyms) {
		this.synonyms = synonyms;
	}
}
