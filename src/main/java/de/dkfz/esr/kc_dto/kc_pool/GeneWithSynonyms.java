package de.dkfz.esr.kc_dto.kc_pool;



/**
 * Created on 22.11.2019.
 */
public class GeneWithSynonyms {

	private String name;
	private String entrez_id;
	private String ensembl_id;

	public GeneWithSynonyms(String name, String entrezId, String ensemblId) {
		this.name = name;
		this.ensembl_id = ensemblId;
		this.entrez_id = entrezId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEntrez_id() {
		return entrez_id;
	}

	public void setEntrez_id(String entrez_id) {
		this.entrez_id = entrez_id;
	}

	public String getEnsembl_id() {
		return ensembl_id;
	}

	public void setEnsembl_id(String ensembl_id) {
		this.ensembl_id = ensembl_id;
	}
}
