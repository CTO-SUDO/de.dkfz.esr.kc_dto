package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class Citations extends GsonClass {

	private List<ArticleAbstract> abstracts;
	private List<String> pmids;

	public Citations(List<ArticleAbstract> abstracts, List<String> pmids) {
		this.abstracts = abstracts;
		this.pmids = pmids;
	}

	public Citations() {
	}

	public List<ArticleAbstract> getAbstracts() {
		return abstracts;
	}

	public void setAbstracts(List<ArticleAbstract> abstracts) {
		this.abstracts = abstracts;
	}

	public List<String> getPmids() {
		return pmids;
	}

	public void setPmids(List<String> pmids) {
		this.pmids = pmids;
	}
}
