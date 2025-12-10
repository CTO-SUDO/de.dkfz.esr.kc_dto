package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;

public class Query extends GsonClass {

	private String alteration;
	private String alterationType;
	private String consequence;
	private Integer entrezGeneId;
	private String hgvvs;
	private String hugoSymbol;
	private String id;
	private Integer proteinEnd;
	private Integer proteinStart;
	private String referenceGenome;
	private String svType;
	private String tumorType;
	private String type;

	public Query() {
	}

	public Query(String alteration, String alterationType, String consequence,
			Integer entrezGeneId, String hgvvs, String hugoSymbol, String id, Integer proteinEnd,
			Integer proteinStart, String referenceGenome, String svType, String tumorType,
			String type) {
		this.alteration = alteration;
		this.alterationType = alterationType;
		this.consequence = consequence;
		this.entrezGeneId = entrezGeneId;
		this.hgvvs = hgvvs;
		this.hugoSymbol = hugoSymbol;
		this.id = id;
		this.proteinEnd = proteinEnd;
		this.proteinStart = proteinStart;
		this.referenceGenome = referenceGenome;
		this.svType = svType;
		this.tumorType = tumorType;
		this.type = type;
	}

	public String getAlteration() {
		return alteration;
	}

	public void setAlteration(String alteration) {
		this.alteration = alteration;
	}

	public String getAlterationType() {
		return alterationType;
	}

	public void setAlterationType(String alterationType) {
		this.alterationType = alterationType;
	}

	public String getConsequence() {
		return consequence;
	}

	public void setConsequence(String consequence) {
		this.consequence = consequence;
	}

	public Integer getEntrezGeneId() {
		return entrezGeneId;
	}

	public void setEntrezGeneId(Integer entrezGeneId) {
		this.entrezGeneId = entrezGeneId;
	}

	public String getHgvvs() {
		return hgvvs;
	}

	public void setHgvvs(String hgvvs) {
		this.hgvvs = hgvvs;
	}

	public String getHugoSymbol() {
		return hugoSymbol;
	}

	public void setHugoSymbol(String hugoSymbol) {
		this.hugoSymbol = hugoSymbol;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Integer getProteinEnd() {
		return proteinEnd;
	}

	public void setProteinEnd(Integer proteinEnd) {
		this.proteinEnd = proteinEnd;
	}

	public Integer getProteinStart() {
		return proteinStart;
	}

	public void setProteinStart(Integer proteinStart) {
		this.proteinStart = proteinStart;
	}

	public String getReferenceGenome() {
		return referenceGenome;
	}

	public void setReferenceGenome(String referenceGenome) {
		this.referenceGenome = referenceGenome;
	}

	public String getSvType() {
		return svType;
	}

	public void setSvType(String svType) {
		this.svType = svType;
	}

	public String getTumorType() {
		return tumorType;
	}

	public void setTumorType(String tumorType) {
		this.tumorType = tumorType;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}
