package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class IndicatorQueryTreatment extends GsonClass {

	private List<ArticleAbstract> abstracts;
	private List<String> alterations;
	private List<String> approvedIndications;
	private String description;
	private List<Drug> drugs;
	private String level;
	private TumorType levelAssociatedCancerType;
	private List<String> pmids;

	public IndicatorQueryTreatment() {
	}

	public IndicatorQueryTreatment(List<ArticleAbstract> abstracts,
			List<String> alterations, List<String> approvedIndications, String description,
			List<Drug> drugs, String level, TumorType levelAssociatedCancerType,
			List<String> pmids) {
		this.abstracts = abstracts;
		this.alterations = alterations;
		this.approvedIndications = approvedIndications;
		this.description = description;
		this.drugs = drugs;
		this.level = level;
		this.levelAssociatedCancerType = levelAssociatedCancerType;
		this.pmids = pmids;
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

	public List<String> getApprovedIndications() {
		return approvedIndications;
	}

	public void setApprovedIndications(List<String> approvedIndications) {
		this.approvedIndications = approvedIndications;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Drug> getDrugs() {
		return drugs;
	}

	public void setDrugs(List<Drug> drugs) {
		this.drugs = drugs;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public TumorType getLevelAssociatedCancerType() {
		return levelAssociatedCancerType;
	}

	public void setLevelAssociatedCancerType(TumorType levelAssociatedCancerType) {
		this.levelAssociatedCancerType = levelAssociatedCancerType;
	}

	public List<String> getPmids() {
		return pmids;
	}

	public void setPmids(List<String> pmids) {
		this.pmids = pmids;
	}
}
