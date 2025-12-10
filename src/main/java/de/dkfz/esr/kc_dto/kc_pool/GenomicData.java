package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.JsonObjectDeserializer;
import de.dkfz.esr.json_library.datetransformer.JsonObjectSerializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.adapter.TranscriptGSONAdapterFactory;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

public class GenomicData extends GsonClass implements Cloneable, Comparable<GenomicData> {

	private UUID id;
	private String pid;
	private String sample;
	private String gene;
	private List<String> knowledgebases;
	private EvidenceLevel evidence_level;
	@JsonSerialize(using = JsonObjectSerializer.class)
	@JsonDeserialize(using = JsonObjectDeserializer.class)
	private JsonObject alterations;

	@JsonSerialize(using = JsonObjectSerializer.class)
	@JsonDeserialize(using = JsonObjectDeserializer.class)
	@Deprecated
	private JsonObject attributes;

	@Deprecated
	public JsonObject getAttributes() {
		return attributes;
	}

	@Deprecated
	public void setAttributes(JsonObject attributes) {
		this.attributes = attributes;
	}

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;
	private transient List<GenomicData> partner_gene;
	private transient List<GenomicData> partner_fusion;
	private Boolean biomarker;
	private transient final Type listType = new TypeToken<List<String>>() {
	}.getType();

	public List<String> getListFromJsonArray(JsonArray ja) {
		return new Gson().fromJson(ja, listType);
	}

	private final transient DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
	private final transient DecimalFormat df = new DecimalFormat("0.00", symbols);

	public GenomicData() {
	}

	public GenomicData(UUID id, String pid, String sample, String gene, List<String> knowledgebases,
			EvidenceLevel evidence_level, JsonObject alterations, LocalDateTime entry_date,
			Boolean biomarker) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.gene = gene;
		this.knowledgebases = knowledgebases;
		this.evidence_level = evidence_level;
		this.alterations = alterations;
		this.entry_date = entry_date;
		this.biomarker = biomarker;
	}

	public List<String> getValues() {
		List<String> values = new ArrayList<>();
		if (alterations.get("gene_fusion") != null) {
			values.add(
					"Fusion: " + getFusion());
		}
		if (alterations.get("fusion_type") != null) {
			values.add(
					"Type: " + getFusionType());
		}
		if (alterations.get("exonic_classification") != null) {
			values.add(
					"Exonic Classification: " + alterations.get("exonic_classification").getAsString());
		}
		if (alterations.get("variant_on_protein") != null) {
			values.add("Variant on Protein: p." + alterations.get("variant_on_protein").getAsString());
		}
		if (alterations.get("variant_on_gene") != null) {
			values.add("Variant on Gene: c." + alterations.get("variant_on_gene").getAsString());
		}
		if (alterations.get("base_ref") != null) {
			values.add("Base REF: " + alterations.get("base_ref").getAsString());
		}
		if (alterations.get("base_alt") != null) {
			values.add("Base ALT: " + alterations.get("base_alt").getAsString());
		}
		if (alterations.get("cnv_type") != null) {
			values.add("CNV Type: " + getCnv_typesAsString());
		}
		if (alterations.get("tcn") != null) {
			values.add(
					"TCN: " + alterations.get("tcn").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP) + "/"
							+ alterations.get("ploidy").getAsString() + "P (" + alterations.get(
							"tcn_ploidy_ratio").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
							+ "-fold)");
		}
		if (alterations.get("rpkm_rank") != null) {
			values.add("Rank: " + alterations.get("rpkm_rank").getAsInt());
		}
		if (alterations.get("fold_change") != null) {
			values.add("Fold-change: " + alterations.get("fold_change").getAsString());
		}
		if (alterations.get("allele_frequency") != null) {
			values.add(
					"Allele Frequency: " + alterations.get("allele_frequency").getAsBigDecimal()
							.setScale(2, RoundingMode.HALF_UP).toString());
		}
		if (alterations.get("tumor_dna_af") != null) {
			values.add("DNA-AF Tumor: " + alterations.get("tumor_dna_af").getAsBigDecimal()
					.setScale(2, RoundingMode.HALF_UP).toString());
		}
		if (alterations.get("tumor_rna_af") != null) {
			values.add("RNA-AF Tumor: " + alterations.get("tumor_rna_af").getAsBigDecimal()
					.setScale(2, RoundingMode.HALF_UP).toString());
		}
		if (alterations.get("control_dna_af") != null) {
			values.add("DNA-AF Control: " + alterations.get("control_dna_af").getAsBigDecimal()
					.setScale(2, RoundingMode.HALF_UP).toString());
		}
		if (alterations.get("position") != null) {
			values.add(
					"Position: " + alterations.get("chrom").getAsString() + ":" + alterations.get("position")
							.getAsString());
		}
		if (alterations.get("start") != null) {
			values.add("Position: " + alterations.get("chrom").getAsString() + ":" + alterations.get(
					"start").getAsString() + "-" + alterations.get("end").getAsString());
		}
		if (alterations.get("breakpoint") != null) {
			values.add("Breakpoint: " + alterations.get("breakpoint").getAsString());
		}
		if (alterations.get("breakpoint_1") != null) {
			values.add(
					"Breakpoints: " + alterations.get("breakpoint_1").getAsString() + "|" + alterations.get(
							"breakpoint_2").getAsString());
		}
		if (alterations.get("event_size") != null) {
			values.add("Size: " + alterations.get("event_size").getAsString());
		}
		if (alterations.get("strand_1") != null) {
			values.add(
					"Strand: " + alterations.get("strand_1").getAsString() + "|" + alterations.get("strand_2")
							.getAsString());
		}
		if (alterations.get("site_1") != null) {
			values.add(
					"Sites: " + alterations.get("site_1").getAsString() + "|" + alterations.get("site_2")
							.getAsString());
		}
		if (alterations.get("split_reads_1") != null) {
			values.add(
					"Split Reads: " + alterations.get("split_reads_1").getAsString() + "|" + alterations.get(
							"split_reads_2").getAsString());
		}
		if (alterations.get("z_score") != null) {
			values.add("Z-score: " + alterations.get("z_score").getAsString());
		}
		if (alterations.get("expression") != null) {
			values.add("Expression: " + alterations.get("expression").getAsString());
		}
		if (alterations.get("reference_cohort") != null && alterations.get("rpkm_rank") != null) {
			values.add(
					alterations.get("reference_cohort").getAsString() + ": " + alterations.get("rpkm_rank")
							.getAsInt());
		}
		if (alterations.get("pipeline") != null) {
			values.add("Pipeline: " + alterations.get("pipeline").getAsString());
		}
		if (alterations.get("dbsnp") != null) {
			values.add("dbSNP: " + alterations.get("dbsnp").getAsString());
		}
		if (alterations.get("filter") != null) {
			values.add("Filter: " + alterations.get("filter").getAsString());
		}
		if (alterations.get("filters") != null) {
			values.add("Filter: " + alterations.get("filters").getAsString());
		}
		if (alterations.get("reclassification") != null) {
			values.add("Classification: " + alterations.get("reclassification").getAsString());
		}
		if (alterations.get("confidence") != null) {
			values.add("Confidence: " + alterations.get("confidence").getAsString());
		}
		if (alterations.get("annovar_function") != null) {
			values.add("Function: " + alterations.get("annovar_function").getAsString());
		}
		if (alterations.get("bp_genes") != null) {
			values.add("BP Genes: " + alterations.get("bp_genes").getAsString());
		}
		if (alterations.get("sv_type") != null) {
			values.add("SV Type: " + alterations.get("sv_type").getAsString());
		}
		if (alterations.get("event_score") != null) {
			values.add("Event Score: " + alterations.get("event_score").getAsString());
		}
		if (alterations.get("direct_fusion_candidates") != null) {
			values.add(
					"Direct Fusion Candidates: " + alterations.get("direct_fusion_candidates").getAsString());
		}
		if (alterations.get("vep_most_severe_consequence") != null) {
			values.add("VEP Most Severe Consequence: " + alterations.get("vep_most_severe_consequence")
					.getAsString());
		}
		if (alterations.get("charger_score") != null) {
			values.add("Charger Score: " + alterations.get("charger_score").getAsString());
		}
		if (alterations.get("charger_classification") != null) {
			values.add(
					"Charger Classification: " + alterations.get("charger_classification").getAsString());
		}
		if (alterations.get("charger_summary") != null) {
			values.add("Charger Summary: " + alterations.get("charger_summary").getAsString());
		}
		if (alterations.get("clinvar_pathogenicity") != null) {
			values.add(
					"ClinVar Pathogenicity: " + alterations.get("clinvar_pathogenicity").getAsString());
		}
		if (alterations.get("all_functional_consensus") != null) {
			values.add(
					"All Functional Consensus: " + alterations.get("all_functional_consensus").getAsString());
		}
		if (alterations.get("cadd_phred") != null) {
			values.add("CADD_PHRED: " + alterations.get("cadd_phred").getAsString());
		}
		if (alterations.get("impact") != null) {
			values.add("Impact: " + alterations.get("impact").getAsString());
		}
		if (alterations.get("rna_variant_expression") != null) {
			values.add(
					"RNA Variant Expression: " + alterations.get("rna_variant_expression").getAsString());
		}
		if (alterations.get("max_gnom_ad_af") != null) {
			values.add("Max GnomAD AF: " + alterations.get("max_gnom_ad_af").getAsString());
		}
		if (alterations.get("acmg_classification") != null) {
			values.add("ACMG Classification: " + alterations.get("acmg_classification").getAsString());
		}
		if (alterations.get("clinvar_traits") != null) {
			values.add("ClinVar Traits: " + alterations.get("clinvar_traits").getAsString());
		}
		if (alterations.get("closest_genomic_breakpoint_1") != null) {
			values.add("Closest Genomic Breakpoint 1: " + alterations.get("closest_genomic_breakpoint_1")
					.getAsString());
		}
		if (alterations.get("closest_genomic_breakpoint_2") != null) {
			values.add("Closest Genomic Breakpoint 2: " + alterations.get("closest_genomic_breakpoint_2")
					.getAsString());
		}
		if (alterations.get("coverage_1") != null) {
			values.add("Coverage 1: " + alterations.get("coverage_1").getAsString());
		}
		if (alterations.get("coverage_2") != null) {
			values.add("Coverage 2: " + alterations.get("coverage_2").getAsString());
		}
		if (alterations.get("direction_1") != null) {
			values.add("Direction 1: " + alterations.get("direction_1").getAsString());
		}
		if (alterations.get("direction_2") != null) {
			values.add("Direction 2: " + alterations.get("direction_2").getAsString());
		}
		if (alterations.get("discordant_mates") != null) {
			values.add("Discordant Mates: " + alterations.get("discordant_mates").getAsString());
		}
		if (alterations.get("fusion_transcript") != null) {
			values.add("Fusion Transcript: " + alterations.get("fusion_transcript").getAsString());
		}
		if (alterations.get("peptide_sequence") != null) {
			values.add("Peptide sequence: " + alterations.get("peptide_sequence").getAsString());
		}
		if (alterations.get("read_identifiers") != null) {
			values.add("Read Identifiers: " + alterations.get("read_identifiers").getAsString());
		}
		if (alterations.get("retained_protein_domains") != null) {
			values.add(
					"Retained Protein Domains: " + alterations.get("retained_protein_domains").getAsString());
		}
		if (alterations.get("fusion_tags") != null) {
			values.add("Fusion Tags: " + alterations.get("fusion_tags").getAsString());
		}
		if (alterations.get("transcript_id_1") != null) {
			values.add("Transcript ID 1: " + alterations.get("transcript_id_1").getAsString());
		}
		if (alterations.get("transcript_id_2") != null) {
			values.add("Transcript ID 2: " + alterations.get("transcript_id_2").getAsString());
		}
		if (alterations.get("fusion_type") != null) {
			values.add("Fusion Type: " + alterations.get("fusion_type").getAsString());
		}
		if (alterations.get("reading_frame") != null) {
			values.add("Reading Frame: " + alterations.get("reading_frame").getAsString());
		}
		return values;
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

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getGene() {
		return gene;
	}

	public boolean isOverExpression(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (getFoldchange() != null && foldchange != null && getFoldchange().compareTo(foldchange) >= 0)
				|| (getRank() != null && rank != null && getRank() <= rank)
				|| (getZ_score() != null && zscore != null && getZ_score().compareTo(zscore) >= 0);
	}

	public boolean isUnderExpression(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (getFoldchange() != null && foldchange != null && getFoldchange().compareTo(foldchange) <= 0)
				|| (getRank() != null && rank != null && getRank() >= rank)
				|| (getZ_score() != null && zscore != null && getZ_score().compareTo(zscore) <= 0);
	}

	public boolean isVeryOverExpression(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (getFoldchange() != null && foldchange != null && getFoldchange().compareTo(foldchange) >= 0)
				|| (getRank() != null && rank != null && getRank() <= rank)
				|| (getZ_score() != null && zscore != null && getZ_score().compareTo(zscore) >= 0);
	}

	public boolean isVeryUnderExpression(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (getFoldchange() != null && foldchange != null && getFoldchange().compareTo(foldchange) <= 0)
				|| (getRank() != null && rank != null && getRank() >= rank)
				|| (getZ_score() != null && zscore != null && getZ_score().compareTo(zscore) <= 0);
	}

	public boolean isWhiteListingGene(){
		if(alterations.get("confidence") != null &&
				(getType().toLowerCase().contains("snv") || getType().toLowerCase().contains("indel"))
		&& alterations.get("confidence").isJsonPrimitive() && alterations.get("confidence").getAsJsonPrimitive().isNumber()) {
			int conf = alterations.get("confidence").getAsInt();
			if (getType().toLowerCase().contains("snv"))
				return conf < 8;
			if (getType().toLowerCase().contains("indel"))
				return conf < 7;
		}
 return false;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public List<String> getKnowledgebases() {
		return knowledgebases;
	}

	public void setKnowledgebases(List<String> knowledgebases) {
		this.knowledgebases = knowledgebases;
	}

	public EvidenceLevel getEvidence_level() {
		return evidence_level != null ? evidence_level
				: new EvidenceLevel("", BigDecimal.valueOf(-1000.0F), "", "");
	}

	public void setEvidence_level(EvidenceLevel evidence_level) {
		this.evidence_level = evidence_level;
	}

	public JsonObject getAlterations() {
		return alterations;
	}

	public void setAlterations(JsonObject alterations) {
		this.alterations = alterations;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	public List<GenomicData> getPartner_gene() {
		return partner_gene;
	}

	public void setPartner_gene(List<GenomicData> partner_gene) {
		this.partner_gene = partner_gene;
	}

	public List<GenomicData> getPartner_fusion() {
		return partner_fusion;
	}

	public void setPartner_fusion(List<GenomicData> partner_fusion) {
		this.partner_fusion = partner_fusion;
	}

	public Boolean getBiomarker() {
		return biomarker != null ? biomarker : false;
	}

	public void setBiomarker(Boolean biomarker) {
		this.biomarker = biomarker;
	}

	public BigDecimal getScore() {
		switch (getType()) {
			case "MNV":
				return new BigDecimal("10.0");
			case "Indel Germline":
				return new BigDecimal("5.0");
			case "SNV Germline":
				return new BigDecimal("7.0");
			case "SVN":
				return new BigDecimal("9.0");
			case "Indel":
				return new BigDecimal("6.0");
			case "gSmVs":
				return new BigDecimal("8.5");
			case "Fusion":
				return new BigDecimal("2.0");
			case "SV":
				return new BigDecimal("4.0");
			case "NV":
				return new BigDecimal("3.0");
			case "RNA":
				return new BigDecimal("1.0");
			default:
				return new BigDecimal("0.0");
		}
	}

	public String getReferenceGenome() {
		return alterations.get("ref_genome") != null ? alterations.get("ref_genome").getAsString() : "";
	}

	@Override
	public int compareTo(GenomicData o) {
		return o.getScore().compareTo(getScore());
	}

	public String getType() {
		return alterations.get("type") != null ? alterations.get("type").getAsString() : "";
	}

	public String getGene_nr() {
		return alterations.get("gene_number") != null ? alterations.get("gene_number").getAsString()
				: "";
	}

	public String getSVPartnerGeneNo() {
		if (getGene_nr().equals("Gene 1")) {
			return "Gene 2";
		} else if (getGene_nr().equals("Gene 2")) {
			return "Gene 1";
		} else {
			return "";
		}
	}

	public Position getPosition() {
		if (getAlterations().get("chrom") != null && getAlterations().get("position") != null) {
			return new Position(getAlterations().get("chrom").getAsString(),
					getAlterations().get("position").getAsInt(),
					getAlterations().get("position").getAsInt(),
					getAlterations().get("type").getAsString());
		} else if (getAlterations().get("chrom") != null && getAlterations().get("start") != null
				&& getAlterations().get("end") != null) {
			return new Position(getAlterations().get("chrom").getAsString(),
					getAlterations().get("start").getAsInt(),
					getAlterations().get("end").getAsInt(),
					getAlterations().get("type").getAsString());
		} else if (getAlterations().get("chrom_1") != null
				&& getAlterations().get("position_1") != null) {
			return new Position(getAlterations().get("chom_1").getAsString(),
					getAlterations().get("position_1").getAsInt(),
					getAlterations().get("position_1").getAsInt(),
					getAlterations().get("type").getAsString());
		} else if (getAlterations().get("chrom_2") != null
				&& getAlterations().get("position_2") != null) {
			return new Position(getAlterations().get("chom_2").getAsString(),
					getAlterations().get("position_2").getAsInt(),
					getAlterations().get("position_2").getAsInt(),
					getAlterations().get("type").getAsString());
		} else {
			return null;
		}
	}

	public List<String> getCnv_types() {
		List<String> cnv_types = new ArrayList<>();
		if (alterations.get("cnv_type") != null) {
			try {
				cnv_types.addAll(getListFromJsonArray(alterations.get("cnv_type").getAsJsonArray()));
			} catch (IllegalStateException e) {
				cnv_types.add(alterations.get("cnv_type").getAsString());
			}
		}
		return cnv_types.stream().sorted().collect(Collectors.toList());
	}

	public String getCnv_typesAsString() {
		return StringUtils.join(getCnv_types(), ", ");
	}

	public String getExonic_classification() {
		return getAlterations().get("exonic_classification") != null ?
				getAlterations().get("exonic_classification").getAsString().replace("SNV", "").trim()
				: "";
	}

	public String getClassification() {
		return getAlterations().get("exonic_classification") != null ?
				getAlterations().get("exonic_classification").getAsString().trim()
				: getAlterations().get("variant_classification") != null ?
						getAlterations().get("variant_classification").getAsString().trim()
						: "";
	}

	public String getGermlineInfo() {
		if (alterations.get("type").getAsString().equalsIgnoreCase("SNV Germline") ||
				alterations.get("type").getAsString().equalsIgnoreCase("Indel Germline") ||
				alterations.get("type").getAsString().equalsIgnoreCase("gSmVs")
		) {
			StringBuilder sb = new StringBuilder();
			String exonic_classification = getClassification();
			String variant_on_protein =
					alterations.get("variant_on_protein") != null ? alterations.get("variant_on_protein")
							.getAsString()
							: null;
			String annovar_function =
					alterations.get("annovar_function") != null ? alterations.get("annovar_function")
							.getAsString() : null;
			if (!exonic_classification.isEmpty() && variant_on_protein != null) {
				sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
			} else if (!exonic_classification.isEmpty()) {
				sb.append(exonic_classification);
			} else if (variant_on_protein != null) {
				sb.append("(p.").append(variant_on_protein).append(")");
			} else {
				sb.append(" - ");
			}
			if (annovar_function != null) {
				sb.append(", ").append(annovar_function);
			}
			return sb.toString();
		} else {
			return null;
		}
	}

	public String getVariant_on_protein() {
		return getAlterations().get("variant_on_protein") != null ?
				getAlterations().get("variant_on_protein").getAsString().trim()
				: "";
	}

	public String getVariant_on_gene() {
		return getAlterations().get("variant_on_gene") != null ?
				getAlterations().get("variant_on_gene").getAsString().trim()
				: "";
	}

	public String getAnnovar_function() {
		return getAlterations().get("annovar_function") != null ?
				getAlterations().get("annovar_function").getAsString().trim()
				: "";
	}

	public String getSv_type() {
		return getAlterations().get("sv_type") != null ? getAlterations().get("sv_type").getAsString()
				: "";
	}

	public BigDecimal getTumor_dna_af() {
		return getAlterations().get("tumor_dna_af") != null ?
				getAlterations().get("tumor_dna_af").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public BigDecimal getAllele_Frequency() {
		return getAlterations().get("allele_frequency") != null ?
				getAlterations().get("allele_frequency").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public List<BigDecimal> getAllAllele_Frequency() {
		List<BigDecimal> all = new ArrayList<>();
		if (getTumor_dna_af() != null) {
			all.add(getTumor_dna_af());
		}
		if (getTumor_rna_af() != null) {
			all.add(getTumor_rna_af());
		}
		if (getAllele_Frequency() != null) {
			all.add(getAllele_Frequency());
		}
		if (getControl_control_af() != null) {
			all.add(getControl_control_af());
		}
		return all;
	}

	public BigDecimal getControl_control_af() {
		return getAlterations().get("control_control_af") != null ?
				getAlterations().get("control_control_af").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP) : null;
	}

	public BigDecimal getZ_score() {
		return getAlterations().get("z_score") != null ?
				getAlterations().get("z_score").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP) : null;
	}

	public BigDecimal getTumor_rna_af() {
		return getAlterations().get("tumor_rna_af") != null ?
				getAlterations().get("tumor_rna_af").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public BigDecimal getTcn_ploidy_ratio() {
		return getAlterations().get("tcn_ploidy_ratio") != null ?
				getAlterations().get("tcn_ploidy_ratio").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public BigDecimal getPloidy() {
		return getAlterations().get("ploidy") != null ?
				getAlterations().get("ploidy").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public BigDecimal getTcn() {
		return getAlterations().get("tcn") != null ?
				getAlterations().get("tcn").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public BigDecimal getFoldchange() {
		return getAlterations().get("fold_change") != null ?
				getAlterations().get("fold_change").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public BigDecimal getExpression() {
		return getAlterations().get("expression") != null ?
				getAlterations().get("expression").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP)
				: null;
	}

	public Integer getRank() {
		return getAlterations().get("rpkm_rank") != null ?
				getAlterations().get("rpkm_rank").getAsInt() : null;
	}

	public String getReference_cohort() {
		return getAlterations().get("reference_cohort") != null ? getAlterations().get(
				"reference_cohort").getAsString() : "";
	}

	public List<String> getGene_partner() {
		List<String> cnv_types = new ArrayList<>();
		if (alterations.get("gene_partner") != null) {
			try {
				cnv_types.addAll(getListFromJsonArray(alterations.get("gene_partner").getAsJsonArray()));
			} catch (IllegalStateException e) {
				cnv_types.add(alterations.get("gene_partner").getAsString());
			}
		}
		return cnv_types.stream().sorted().collect(Collectors.toList());
	}

	public List<String> getGene_fusion() {
		List<String> cnv_types = new ArrayList<>();
		if (alterations.get("gene_fusion") != null) {
			try {
				cnv_types.addAll(getListFromJsonArray(alterations.get("gene_fusion").getAsJsonArray()));
			} catch (IllegalStateException e) {
				cnv_types.add(alterations.get("gene_fusion").getAsString());
			}
		}
		return cnv_types.stream().sorted().collect(Collectors.toList());
	}


	public String getFusionHtml() {
		StringBuilder sb = new StringBuilder();
		String gene_1 =
				alterations.get("gene_partner") != null ? "<b>" + getGene() + "</b>, "
						+ getGenePartnerAsString()
						: (getGene() != null && !getGene().isEmpty() ? "<b>" + getGene() + "</b>" : null);
		String gene_2 =
				alterations.get("gene_fusion") != null ? getFusionPartnerAsString()
						: null;
		String gene_number =
				alterations.get("gene_number") != null ? alterations.get("gene_number").getAsString()
						: null;
		if (gene_number != null) {
			if (gene_number.equals("Gene 1")) {
				if (gene_1 != null) {
					sb.append(gene_1);
				} else {
					sb.append(" - ");
				}
				sb.append(" | ");
				if (gene_2 != null && !gene_2.isEmpty()) {
					sb.append(gene_2);
				} else {
					sb.append(" - ");
				}
			} else if (gene_number.equals("Gene 2")) {
				if (gene_2 != null && !gene_2.isEmpty()) {
					sb.append(gene_2);
				} else {
					sb.append(" - ");
				}
				sb.append(" | ");
				if (gene_1 != null) {
					sb.append(gene_1);
				} else {
					sb.append(" - ");
				}
			}
		} else {
			if (gene_1 != null) {
				sb.append(gene_1);
			} else {
				sb.append(" - ");
			}
			sb.append(" | ");
			if (gene_2 != null && !gene_2.isEmpty()) {
				sb.append(gene_2);
			} else {
				sb.append(" - ");
			}
		}
		return sb.toString();
	}

	public String getFusion() {
		StringBuilder sb = new StringBuilder();
		String gene_1 =
				alterations.get("gene_partner") != null ? getGene() + ", " + getGenePartnerAsString()
						: getGene();
		String gene_2 =
				alterations.get("gene_fusion") != null ? getFusionPartnerAsString() : null;
		String gene_number =
				alterations.get("gene_number") != null ? alterations.get("gene_number").getAsString()
						: null;
		if (gene_number != null) {
			if (gene_number.equals("Gene 1")) {
				if (gene_1 != null && !gene_1.isEmpty()) {
					sb.append(gene_1);
				} else {
					sb.append(" - ");
				}
				sb.append(" | ");
				if (gene_2 != null && !gene_2.isEmpty()) {
					sb.append(gene_2);
				} else {
					sb.append(" - ");
				}
			} else if (gene_number.equals("Gene 2")) {
				if (gene_2 != null && !gene_2.isEmpty()) {
					sb.append(gene_2);
				} else {
					sb.append(" - ");
				}
				sb.append(" | ");
				if (gene_1 != null && !gene_1.isEmpty()) {
					sb.append(gene_1);
				} else {
					sb.append(" - ");
				}
			}
		} else {
			if (gene_1 != null && !gene_1.isEmpty()) {
				sb.append(gene_1);
			} else {
				sb.append(" - ");
			}
			sb.append(" | ");
			if (gene_2 != null && !gene_2.isEmpty()) {
				sb.append(gene_2);
			} else {
				sb.append(" - ");
			}
		}
		return sb.toString();
	}

	public String getGenePartnerAsString() {
		return StringUtils.join(getGene_partner(), ", ");
	}

	public String getFusionPartnerAsString() {
		return StringUtils.join(getGene_fusion(), ", ");
	}

	public UUID getPartner_nr() {
		return alterations.get("partner_nr") != null ? UUID.fromString(
				alterations.get("partner_nr").getAsString()) : null;
	}

	public String getFusion_nr() {
		return alterations.get("fusion_nr") != null ? alterations.get("fusion_nr").getAsString() : null;
	}

	public String getFusionType() {
		return alterations.get("fusion_type") != null ? alterations.get("fusion_type").getAsString()
				: null;
	}

	public List<Transcript> getTranscripts() {
		if (alterations.get("transcripts") != null) {
			Type type = new TypeToken<List<Transcript>>() {
			}.getType();
			List<Transcript> transcripts = getNewGson().fromJson(
					alterations.get("transcripts").getAsJsonArray(), type);
			return transcripts.stream().filter(Objects::nonNull).sorted().collect(Collectors.toList());
		} else {
			return new ArrayList<>();
		}
	}

	public Transcript getCanonical_transcript() {
		return getTranscripts() != null && !getTranscripts().isEmpty() ? getTranscripts().get(0) : null;
	}

	public String toJSON() {
		Gson gson = getNewGson();
		return gson.toJson(this);
	}

	public Gson getNewGson() {
		return (new GsonBuilder())
				.registerTypeAdapterFactory(new TranscriptGSONAdapterFactory())
				.disableHtmlEscaping().create();
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(id, pid, sample, gene, entry_date,
						knowledgebases != null ? knowledgebases : new ArrayList<>(),
						evidence_level != null ? evidence_level.hashCode() : 0,
						alterations != null ? alterations.hashCode() : 0
				);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			GenomicData s = (GenomicData) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		GenomicData clone = (GenomicData) super.clone();
		clone.setEvidence_level(getEvidence_level().clone());
		return clone;
	}
}
