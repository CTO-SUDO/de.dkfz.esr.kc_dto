package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class IndicatorQueryResp extends GsonClass {

	private Boolean alleleExist;
	private String dataVersion;
	private List<Implication> diagnosticImplications;
	private String diagnosticSummary;
	private Boolean geneExist;
	private String geneSummary;
	private String highestDiagnosticImplicationLevel;
	private String highestPrognosticImplicationLevel;
	private String highestResistanceLevel;
	private String highestSensitiveLevel;
	private Boolean hotspot;
	private String lastUpdate;
	private MutationEffectResp mutationEffect;
	private String oncogenic;
	private List<String> otherSignificantResistanceLevels;
	private List<String> otherSignificantSensitiveLevels;
	private List<Implication> prognosticImplications;
	private String prognosticSummary;
	private Query query;
	private List<IndicatorQueryTreatment> treatments;
	private Boolean variantExist;
	private String tumorTypeSummary;
	private Boolean vus;
	private String variantSummary;

	public IndicatorQueryResp() {
	}

	public IndicatorQueryResp(Boolean alleleExist, String dataVersion,
			List<Implication> diagnosticImplications, String diagnosticSummary,
			Boolean geneExist, String geneSummary, String highestDiagnosticImplicationLevel,
			String highestPrognosticImplicationLevel, String highestResistanceLevel,
			String highestSensitiveLevel, Boolean hotspot, String lastUpdate,
			MutationEffectResp mutationEffect, String oncogenic,
			List<String> otherSignificantResistanceLevels,
			List<String> otherSignificantSensitiveLevels,
			List<Implication> prognosticImplications, String prognosticSummary,
			Query query, List<IndicatorQueryTreatment> treatments, Boolean variantExist,
			String tumorTypeSummary, Boolean vus, String variantSummary) {
		this.alleleExist = alleleExist;
		this.dataVersion = dataVersion;
		this.diagnosticImplications = diagnosticImplications;
		this.diagnosticSummary = diagnosticSummary;
		this.geneExist = geneExist;
		this.geneSummary = geneSummary;
		this.highestDiagnosticImplicationLevel = highestDiagnosticImplicationLevel;
		this.highestPrognosticImplicationLevel = highestPrognosticImplicationLevel;
		this.highestResistanceLevel = highestResistanceLevel;
		this.highestSensitiveLevel = highestSensitiveLevel;
		this.hotspot = hotspot;
		this.lastUpdate = lastUpdate;
		this.mutationEffect = mutationEffect;
		this.oncogenic = oncogenic;
		this.otherSignificantResistanceLevels = otherSignificantResistanceLevels;
		this.otherSignificantSensitiveLevels = otherSignificantSensitiveLevels;
		this.prognosticImplications = prognosticImplications;
		this.prognosticSummary = prognosticSummary;
		this.query = query;
		this.treatments = treatments;
		this.variantExist = variantExist;
		this.tumorTypeSummary = tumorTypeSummary;
		this.vus = vus;
		this.variantSummary = variantSummary;
	}

	public Boolean getAlleleExist() {
		return alleleExist;
	}

	public void setAlleleExist(Boolean alleleExist) {
		this.alleleExist = alleleExist;
	}

	public String getDataVersion() {
		return dataVersion;
	}

	public void setDataVersion(String dataVersion) {
		this.dataVersion = dataVersion;
	}

	public List<Implication> getDiagnosticImplications() {
		return diagnosticImplications;
	}

	public void setDiagnosticImplications(
			List<Implication> diagnosticImplications) {
		this.diagnosticImplications = diagnosticImplications;
	}

	public String getDiagnosticSummary() {
		return diagnosticSummary;
	}

	public void setDiagnosticSummary(String diagnosticSummary) {
		this.diagnosticSummary = diagnosticSummary;
	}

	public Boolean getGeneExist() {
		return geneExist;
	}

	public void setGeneExist(Boolean geneExist) {
		this.geneExist = geneExist;
	}

	public String getGeneSummary() {
		return geneSummary;
	}

	public void setGeneSummary(String geneSummary) {
		this.geneSummary = geneSummary;
	}

	public String getHighestDiagnosticImplicationLevel() {
		return highestDiagnosticImplicationLevel;
	}

	public void setHighestDiagnosticImplicationLevel(String highestDiagnosticImplicationLevel) {
		this.highestDiagnosticImplicationLevel = highestDiagnosticImplicationLevel;
	}

	public String getHighestPrognosticImplicationLevel() {
		return highestPrognosticImplicationLevel;
	}

	public void setHighestPrognosticImplicationLevel(String highestPrognosticImplicationLevel) {
		this.highestPrognosticImplicationLevel = highestPrognosticImplicationLevel;
	}

	public String getHighestResistanceLevel() {
		return highestResistanceLevel;
	}

	public void setHighestResistanceLevel(String highestResistanceLevel) {
		this.highestResistanceLevel = highestResistanceLevel;
	}

	public String getHighestSensitiveLevel() {
		return highestSensitiveLevel;
	}

	public void setHighestSensitiveLevel(String highestSensitiveLevel) {
		this.highestSensitiveLevel = highestSensitiveLevel;
	}

	public Boolean getHotspot() {
		return hotspot;
	}

	public void setHotspot(Boolean hotspot) {
		this.hotspot = hotspot;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public MutationEffectResp getMutationEffect() {
		return mutationEffect;
	}

	public void setMutationEffect(MutationEffectResp mutationEffect) {
		this.mutationEffect = mutationEffect;
	}

	public String getOncogenic() {
		return oncogenic;
	}

	public void setOncogenic(String oncogenic) {
		this.oncogenic = oncogenic;
	}

	public List<String> getOtherSignificantResistanceLevels() {
		return otherSignificantResistanceLevels;
	}

	public void setOtherSignificantResistanceLevels(
			List<String> otherSignificantResistanceLevels) {
		this.otherSignificantResistanceLevels = otherSignificantResistanceLevels;
	}

	public List<String> getOtherSignificantSensitiveLevels() {
		return otherSignificantSensitiveLevels;
	}

	public void setOtherSignificantSensitiveLevels(
			List<String> otherSignificantSensitiveLevels) {
		this.otherSignificantSensitiveLevels = otherSignificantSensitiveLevels;
	}

	public List<Implication> getPrognosticImplications() {
		return prognosticImplications;
	}

	public void setPrognosticImplications(
			List<Implication> prognosticImplications) {
		this.prognosticImplications = prognosticImplications;
	}

	public String getPrognosticSummary() {
		return prognosticSummary;
	}

	public void setPrognosticSummary(String prognosticSummary) {
		this.prognosticSummary = prognosticSummary;
	}

	public Query getQuery() {
		return query;
	}

	public void setQuery(Query query) {
		this.query = query;
	}

	public List<IndicatorQueryTreatment> getTreatments() {
		return treatments;
	}

	public void setTreatments(List<IndicatorQueryTreatment> treatments) {
		this.treatments = treatments;
	}

	public Boolean getVariantExist() {
		return variantExist;
	}

	public void setVariantExist(Boolean variantExist) {
		this.variantExist = variantExist;
	}

	public String getTumorTypeSummary() {
		return tumorTypeSummary;
	}

	public void setTumorTypeSummary(String tumorTypeSummary) {
		this.tumorTypeSummary = tumorTypeSummary;
	}

	public Boolean getVus() {
		return vus;
	}

	public void setVus(Boolean vus) {
		this.vus = vus;
	}

	public String getVariantSummary() {
		return variantSummary;
	}

	public void setVariantSummary(String variantSummary) {
		this.variantSummary = variantSummary;
	}
}
