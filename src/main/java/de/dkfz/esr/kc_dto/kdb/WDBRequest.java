package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.BiomarkerDataTypeEnum;
import de.dkfz.esr.kc_dto.kc_pool.Transcript;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class WDBRequest extends GsonClass {

	private String biomarker;
	private List<String> alteration1;
	private List<String> alteration2;
	private List<String> fusion_partner;
	private List<String> alteration_type;

	private List<String> exonic_classification;
	private List<Transcript> canonical_transcript;
	private List<BigDecimal> foldchange;
	private List<BigDecimal> rpkm;
	private List<BigDecimal> zscore;
	private List<BigDecimal> cn_ploidy_ratio;
	private List<String> cnv_type;
	private List<BiomarkerDataTypeEnum> biomarker_types;
	private List<String> tags;

	public WDBRequest(String biomarker, List<String> tags, List<String> alteration1,
			List<String> alteration2,
			List<String> fusion_partner, List<String> alteration_type,
			List<String> exonic_classification, List<Transcript> canonical_transcript,
			List<BigDecimal> foldchange, List<BigDecimal> rpkm, List<BigDecimal> zscore,
			List<BigDecimal> cn_ploidy_ratio, List<String> cnv_type,
			List<BiomarkerDataTypeEnum> biomarker_types) {
		this.biomarker = biomarker;
		this.alteration1 = alteration1;
		this.alteration2 = alteration2;
		this.fusion_partner = fusion_partner;
		this.alteration_type = alteration_type;
		this.exonic_classification = exonic_classification;
		this.canonical_transcript = canonical_transcript;
		this.foldchange = foldchange;
		this.rpkm = rpkm;
		this.zscore = zscore;
		this.cn_ploidy_ratio = cn_ploidy_ratio;
		this.cnv_type = cnv_type;
		this.biomarker_types = biomarker_types;
		this.tags = tags;
	}

	public WDBRequest(String biomarker, List<String> alteration1, List<String> alteration2,
			List<String> fusion_partner, List<String> alteration_type,
			List<String> exonic_classification,
			List<Transcript> canonical_transcript, List<BigDecimal> foldchange, List<BigDecimal> rpkm,
			List<BigDecimal> zscore, List<BigDecimal> cn_ploidy_ratio, List<String> cnv_type,
			List<BiomarkerDataTypeEnum> biomarker_types) {
		this.biomarker = biomarker;
		this.alteration1 = alteration1;
		this.alteration2 = alteration2;
		this.fusion_partner = fusion_partner;
		this.alteration_type = alteration_type;
		this.exonic_classification = exonic_classification;
		this.canonical_transcript = canonical_transcript;
		this.foldchange = foldchange;
		this.rpkm = rpkm;
		this.zscore = zscore;
		this.cn_ploidy_ratio = cn_ploidy_ratio;
		this.cnv_type = cnv_type;
		this.biomarker_types = biomarker_types;
	}

	public WDBRequest(String biomarker, List<String> alteration_type, String alteration1,
			String alteration2,
			List<String> fusion_partner, BiomarkerDataTypeEnum biomarker_type) {
		this.biomarker = biomarker;
		List<String> alterations1 = new ArrayList<>();
		alterations1.add(alteration1);
		this.alteration1 = alterations1;
		List<String> alterations2 = new ArrayList<>();
		alterations1.add(alteration2);
		this.alteration2 = alterations2;
		List<BiomarkerDataTypeEnum> biomarker_types = new ArrayList<>();
		biomarker_types.add(biomarker_type);
		this.biomarker_types = biomarker_types;
		this.fusion_partner = fusion_partner;
		this.alteration_type = alteration_type;
	}

	public WDBRequest() {
	}

	public List<String> getTags() {
		return tags;
	}

	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public List<BiomarkerDataTypeEnum> getBiomarker_types() {
		return biomarker_types;
	}

	public void setBiomarker_types(
			List<BiomarkerDataTypeEnum> biomarker_types) {
		this.biomarker_types = biomarker_types;
	}

	public List<String> getExonic_classification() {
		return exonic_classification;
	}

	public void setExonic_classification(List<String> exonic_classification) {
		this.exonic_classification = exonic_classification;
	}

	public List<Transcript> getCanonical_transcript() {
		return canonical_transcript;
	}

	public void setCanonical_transcript(List<Transcript> canonical_transcript) {
		this.canonical_transcript = canonical_transcript;
	}

	public List<BigDecimal> getFoldchange() {
		return foldchange;
	}

	public void setFoldchange(List<BigDecimal> foldchange) {
		this.foldchange = foldchange;
	}

	public List<BigDecimal> getRpkm() {
		return rpkm;
	}

	public void setRpkm(List<BigDecimal> rpkm) {
		this.rpkm = rpkm;
	}

	public List<BigDecimal> getZscore() {
		return zscore;
	}

	public void setZscore(List<BigDecimal> zscore) {
		this.zscore = zscore;
	}

	public List<BigDecimal> getCn_ploidy_ratio() {
		return cn_ploidy_ratio;
	}

	public void setCn_ploidy_ratio(List<BigDecimal> cn_ploidy_ratio) {
		this.cn_ploidy_ratio = cn_ploidy_ratio;
	}

	public List<String> getCnv_type() {
		return cnv_type;
	}

	public void setCnv_type(List<String> cnv_type) {
		this.cnv_type = cnv_type;
	}

	public List<String> getAlteration1() {
		return alteration1;
	}

	public void setAlteration1(List<String> alteration1) {
		this.alteration1 = alteration1;
	}

	public List<String> getAlteration2() {
		return alteration2;
	}

	public void setAlteration2(List<String> alteration2) {
		this.alteration2 = alteration2;
	}

	public List<String> getFusion_partner() {
		return fusion_partner;
	}

	public void setFusion_partner(List<String> fusion_partner) {
		this.fusion_partner = fusion_partner;
	}

	public String getBiomarker() {
		return biomarker;
	}

	public void setBiomarker(String biomarker) {
		this.biomarker = biomarker;
	}

	public List<String> getAlteration_type() {
		return alteration_type;
	}

	public void setAlteration_type(List<String> alteration_type) {
		this.alteration_type = alteration_type;
	}
}
