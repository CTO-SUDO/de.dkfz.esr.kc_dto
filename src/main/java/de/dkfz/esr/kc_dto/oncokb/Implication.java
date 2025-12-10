package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class Implication extends GsonClass {

	private List<ArticleAbstract> abstracts;
	private List<String> alterations;
	private String description;
	private String levelOfEvidence;
	private List<String> pmids;
	private TumorType tumorType;

	public Implication() {
	}

	public Implication(List<ArticleAbstract> abstracts, List<String> alterations,
			String description, String levelOfEvidence, List<String> pmids,
			TumorType tumorType) {
		this.abstracts = abstracts;
		this.alterations = alterations;
		this.description = description;
		this.levelOfEvidence = levelOfEvidence;
		this.pmids = pmids;
		this.tumorType = tumorType;
	}

	public List<ArticleAbstract> getAbstracts() {
		return abstracts;
	}

	public void setAbstracts(List<ArticleAbstract> abstracts) {
		this.abstracts = abstracts;
	}

	public List<String> getAlterations() {
		return alterations;
	}

	public void setAlterations(List<String> alterations) {
		this.alterations = alterations;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLevelOfEvidence() {
		return levelOfEvidence;
	}

	public void setLevelOfEvidence(String levelOfEvidence) {
		this.levelOfEvidence = levelOfEvidence;
	}

	public List<String> getPmids() {
		return pmids;
	}

	public void setPmids(List<String> pmids) {
		this.pmids = pmids;
	}

	public TumorType getTumorType() {
		return tumorType;
	}

	public void setTumorType(TumorType tumorType) {
		this.tumorType = tumorType;
	}
}
