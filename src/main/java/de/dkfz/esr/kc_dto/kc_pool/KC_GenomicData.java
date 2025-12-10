package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import de.dkfz.esr.json_library.datetransformer.JsonObjectDeserializer;
import de.dkfz.esr.json_library.datetransformer.JsonObjectSerializer;
import de.dkfz.esr.kc_dto.adapter.TranscriptGSONAdapterFactory;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

@Deprecated
public class KC_GenomicData implements Cloneable, Comparable<KC_GenomicData> {

	private UUID id;
	private String pid;
	private String biosample_id;
	private String gene;
	private String type;
	private String gene_nr;
	private List<String> gene_partner;
	private List<String> gene_fusion;
	private UUID partner_nr;
	private String fusion_nr;
	private List<Transcript> transcripts;
	private String chrom;
	private Integer start_position;
	private Integer end_position;
	private Integer length;
	private String variant_on_gene;
	private String variant_on_protein;
	private List<String> pathways;
	private List<String> effects;
	private List<String> drugs;
	private List<String> knowledgebases;
	private EvidenceLevel evidence_level;
	private BigDecimal score;
	@Deprecated
	private GeneAttributes attributes;
	private transient List<KC_GenomicData> partner_gene;
	private transient List<KC_GenomicData> partner_fusion;
	private Boolean biomarker;

	@JsonSerialize(using = JsonObjectSerializer.class)
	@JsonDeserialize(using = JsonObjectDeserializer.class)
	private JsonObject alterations;

	public KC_GenomicData(UUID id, String pid, String biosample_id, String gene,
			List<Transcript> transcripts,
			List<String> pathways, List<String> effects, List<String> drugs,
			List<String> knowledgebases,
			EvidenceLevel evidence_level, BigDecimal score, JsonObject alterations,
			Boolean biomarker) {
		this.id = id;
		this.pid = pid;
		this.biosample_id = biosample_id;
		this.gene = gene;
		this.transcripts = transcripts;
		this.pathways = pathways;
		this.effects = effects;
		this.drugs = drugs;
		this.knowledgebases = knowledgebases;
		this.evidence_level = evidence_level;
		this.score = score;
		this.alterations = alterations;
		this.biomarker = biomarker;

		if (alterations != null) {
			this.type = alterations.get("type").getAsString();
			if (alterations.get("gene_number") != null) {
				this.gene_nr = alterations.get("gene_number").getAsString();
			}
			this.gene_partner = new ArrayList<>();
			if (alterations.get("gene_partner") != null) {
				for (JsonElement jsonElement : alterations.get("gene_partner").getAsJsonArray()) {
					this.gene_partner.add(jsonElement.getAsString());
				}
			}
			this.gene_fusion = new ArrayList<>();
			if (alterations.get("gene_fusion") != null) {
				for (JsonElement jsonElement : alterations.get("gene_fusion").getAsJsonArray()) {
					this.gene_fusion.add(jsonElement.getAsString());
				}
			}
			if (alterations.get("partner_nr") != null) {
				this.partner_nr = UUID.fromString(alterations.get("partner_nr").getAsString());
			}
			if (alterations.get("fusion_nr") != null) {
				this.fusion_nr = alterations.get("fusion_nr").getAsString();
			}
			if (alterations.get("chrom") != null) {
				this.chrom = alterations.get("chrom").getAsString();
			}
			if (alterations.get("variant_on_gene") != null) {
				this.variant_on_gene = alterations.get("variant_on_gene").getAsString();
			}
			if (alterations.get("variant_on_protein") != null) {
				this.variant_on_protein = alterations.get("variant_on_protein").getAsString();
			}
			if (alterations.get("start_position") != null) {
				this.start_position = alterations.get("start_position").getAsInt();
			}
			if (alterations.get("end_position") != null) {
				this.end_position = alterations.get("end_position").getAsInt();
			}
			if (alterations.get("length") != null) {
				this.length = alterations.get("length").getAsInt();
			}

			this.attributes = new GeneAttributes(alterations);
		}
	}

	public KC_GenomicData(UUID id, String pid, String biosample_id, String gene,
			List<Transcript> transcripts,
			List<String> pathways, List<String> effects, List<String> drugs,
			List<String> knowledgebases,
			EvidenceLevel evidence_level, BigDecimal score, JsonObject alterations) {
		this.id = id;
		this.pid = pid;
		this.biosample_id = biosample_id;
		this.gene = gene;
		this.transcripts = transcripts;
		this.pathways = pathways;
		this.effects = effects;
		this.drugs = drugs;
		this.knowledgebases = knowledgebases;
		this.evidence_level = evidence_level;
		this.score = score;
		this.alterations = alterations;

		if (alterations != null) {
			this.type = alterations.get("type").getAsString();
			if (alterations.get("gene_number") != null) {
				this.gene_nr = alterations.get("gene_number").getAsString();
			}
			if (alterations.get("gene_partner") != null) {
				this.gene_partner = Arrays.asList(
						alterations.get("gene_partner").getAsString().split(", "));
			}
			if (alterations.get("gene_fusion") != null) {
				this.gene_fusion = Arrays.asList(alterations.get("gene_fusion").getAsString().split(", "));
			}
			if (alterations.get("partner_nr") != null) {
				this.partner_nr = UUID.fromString(alterations.get("partner_nr").getAsString());
			}
			if (alterations.get("fusion_nr") != null) {
				this.fusion_nr = alterations.get("fusion_nr").getAsString();
			}
			if (alterations.get("chrom") != null) {
				this.chrom = alterations.get("chrom").getAsString();
			}
			if (alterations.get("variant_on_gene") != null) {
				this.variant_on_gene = alterations.get("variant_on_gene").getAsString();
			}
			if (alterations.get("variant_on_protein") != null) {
				this.variant_on_protein = alterations.get("variant_on_protein").getAsString();
			}
			if (alterations.get("start_position") != null) {
				this.start_position = alterations.get("start_position").getAsInt();
			}
			if (alterations.get("end_position") != null) {
				this.end_position = alterations.get("end_position").getAsInt();
			}
			if (alterations.get("length") != null) {
				this.length = alterations.get("length").getAsInt();
			}

			this.attributes = new GeneAttributes(alterations);
		}
	}

	public KC_GenomicData() {
	}

	public String getFusionHtml() {
		StringBuilder sb = new StringBuilder();
		String gene_1 =
				alterations.get("gene_partner") != null ? "<b>" + getGene() + "</b>, " + alterations.get(
						"gene_partner").getAsString()
						: (getGene() != null && !getGene().isEmpty() ? "<b>" + getGene() + "</b>" : null);
		String gene_2 =
				alterations.get("gene_fusion") != null ? alterations.get("gene_fusion").getAsString()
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
				alterations.get("gene_partner") != null ? getGene() + ", " + alterations.get("gene_partner")
						.getAsString() : getGene();
		String gene_2 =
				alterations.get("gene_fusion") != null ? alterations.get("gene_fusion").getAsString()
						: null;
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

	public JsonObject getAlterations() {
		return alterations;
	}

	public void setAlterations(JsonObject alterations) {
		this.alterations = alterations;
	}

	public List<String> getBiomarkerVariants() {
		List<String> bvs = new ArrayList<>();
		if (StringUtils.isNotBlank(getAttributes().getPipeline())) {
			bvs.add("Pipeline: " + getAttributes().getPipeline());
		}
		if (getAttributes().getEvent_size() != null) {
			bvs.add("Event Size: " + getAttributes().getEvent_size());
		}
		if (getAttributes().getEvent_score() != null) {
			bvs.add("Event Score: " + getAttributes().getEvent_score());
		}
		if (StringUtils.isNotBlank(getAttributes().getDirect_fusion_candidates())) {
			bvs.add("Direct Fusion Candidates: " + getAttributes().getDirect_fusion_candidates());
		}
		if (getAttributes().getGene_nr() != null) {
			bvs.add("Gene No.: " + getAttributes().getGene_nr());
		}
		if (!getType().equals("sv") && StringUtils.isNotBlank(getChrom())) {
			bvs.add("Pos: " + getChrom() + ":" + getStart_position() + (
					(getEnd_position() != null && !getEnd_position().equals(getStart_position())) ? "-"
							+ getEnd_position() : ""));
		}
		if (getType().equals("sv") && getAttributes().getPosition_gene_1() != null) {
			bvs.add("Pos 1: " + getAttributes().getPosition_gene_1());
		}
		if (getType().equals("sv") && getAttributes().getPosition_gene_2() != null) {
			bvs.add("Pos 2: " + getAttributes().getPosition_gene_2());
		}
		if (!getType().equals("sv") && getLength() != null && getLength() > 0) {
			bvs.add("Length: " + getLength());
		}
		if (StringUtils.isNotBlank(getVariant_on_protein())) {
			bvs.add("Position on Protein: " + getVariant_on_protein());
		}
		if (StringUtils.isNotBlank(getAttributes().getGene_1())) {
			bvs.add("Gene 1: " + getAttributes().getGene_1());
		}
		if (StringUtils.isNotBlank(getAttributes().getGene_2())) {
			bvs.add("Gene 2: " + getAttributes().getGene_2());
		}
		if (getAttributes().getTumor_dna_af() != null) {
			bvs.add("Tumor DNA-AF: " + getAttributes().getTumor_dna_af().setScale(2, RoundingMode.HALF_UP)
					.floatValue());
		}
		if (getAttributes().getTumor_rna_af() != null) {
			bvs.add("Tumor RNA-AF: " + getAttributes().getTumor_rna_af().setScale(2, RoundingMode.HALF_UP)
					.floatValue());
		}
		if (getAttributes().getControl_dna_af() != null) {
			bvs.add(
					"Control DNA-AF: " + getAttributes().getControl_dna_af().setScale(2, RoundingMode.HALF_UP)
							.floatValue());
		}
		if (StringUtils.isNotBlank(getAttributes().getExonic_classification())) {
			bvs.add("Exonic Classification: " + getAttributes().getExonic_classification());
		}
		if (StringUtils.isNotBlank(getAttributes().getBase_ref())) {
			bvs.add("REF: " + getAttributes().getBase_ref());
		}
		if (StringUtils.isNotBlank(getAttributes().getBase_alt())) {
			bvs.add("ALT: " + getAttributes().getBase_alt());
		}
		if (StringUtils.isNotBlank(getAttributes().getVep_most_severe_consequence())) {
			bvs.add("VEP Most Severe Consequence: " + getAttributes().getVep_most_severe_consequence());
		}
		if (StringUtils.isNotBlank(getAttributes().getCharger_score())) {
			bvs.add("Charger Score: " + getAttributes().getCharger_score());
		}
		if (StringUtils.isNotBlank(getAttributes().getCharger_summary())) {
			bvs.add("Charger Summary: " + getAttributes().getCharger_summary());
		}
		if (StringUtils.isNotBlank(getAttributes().getCharger_classification())) {
			bvs.add("Charger Classification: " + getAttributes().getCharger_classification());
		}
		if (StringUtils.isNotBlank(getAttributes().getClinvar_pathogenicity())) {
			bvs.add("ClinVar Pathogenicity: " + getAttributes().getClinvar_pathogenicity());
		}
		if (StringUtils.isNotBlank(getAttributes().getAll_functional_consensus())) {
			bvs.add("All Functional Consensus: " + getAttributes().getAll_functional_consensus());
		}
		if (StringUtils.isNotBlank(getAttributes().getCadd_phred())) {
			bvs.add("Cadd Phred: " + getAttributes().getCadd_phred());
		}
		if (StringUtils.isNotBlank(getAttributes().getImpact())) {
			bvs.add("Impact: " + getAttributes().getImpact());
		}
		if (StringUtils.isNotBlank(getAttributes().getRna_variant_expression())) {
			bvs.add("RNA Variant Expression: " + getAttributes().getRna_variant_expression());
		}
		if (StringUtils.isNotBlank(getAttributes().getMax_gnom_ad_af())) {
			bvs.add("Max gnomAD AF: " + getAttributes().getMax_gnom_ad_af());
		}
		if (StringUtils.isNotBlank(getAttributes().getAcmg_classification())) {
			bvs.add("ACMG Classification: " + getAttributes().getAcmg_classification());
		}
		if (StringUtils.isNotBlank(getAttributes().getClassification())) {
			bvs.add("Classification: " + getAttributes().getClassification());
		}
		if (StringUtils.isNotBlank(getAttributes().getSv_type())) {
			bvs.add("SV Type: " + getAttributes().getSv_type());
		}
		if (StringUtils.isNotBlank(getAttributes().getCnv_type())) {
			bvs.add("CNV Type: " + getAttributes().getCnv_type());
		}
		if (getAttributes().getBreakpoint() != null) {
			bvs.add("Breakpoint: " + getAttributes().getBreakpoint());
		}
		if (getAttributes().getReads() != null) {
			bvs.add("Reads: " + getAttributes().getReads());
		}
		if (getAttributes().getTcn_ploidy_ratio() != null) {
			bvs.add("TCN/Ploidy Ratio: " + getAttributes().getTcn_ploidy_ratio()
					.setScale(2, RoundingMode.HALF_UP).floatValue());
		}
		if (getAttributes().getPloidy() != null) {
			bvs.add("Ploidy: " + getAttributes().getPloidy());
		}
		if (getAttributes().getTcn() != null) {
			bvs.add("TCN: " + getAttributes().getTcn().setScale(2, RoundingMode.HALF_UP).floatValue());
		}
		if (getAttributes().getFocal_event() != null) {
			bvs.add("Focal Event: " + getAttributes().getFocal_event());
		}
		if (getAttributes().getFoldchange() != null) {
			bvs.add("Foldchange: " + getAttributes().getFoldchange().setScale(2, RoundingMode.HALF_UP)
					.floatValue());
		}
		if (getAttributes().getZscore() != null) {
			bvs.add(
					"ZScore: " + getAttributes().getZscore().setScale(2, RoundingMode.HALF_UP).floatValue());
		}
		if (getAttributes().getRank() != null) {
			bvs.add("Rank: " + getAttributes().getRank());
		}
		if (StringUtils.isNotBlank(getAttributes().getReference_cohort())) {
			if (getAttributes().getRpkm() != null) {
				bvs.add(getAttributes().getReference_cohort() + ": " + getAttributes().getRpkm()
						.setScale(2, RoundingMode.HALF_UP).floatValue());
			}
			bvs.add("Reference Cohort: " + getAttributes().getReference_cohort());
		} else {
			if (getAttributes().getRpkm() != null) {
				bvs.add(
						"RPKM: " + getAttributes().getRpkm().setScale(2, RoundingMode.HALF_UP).floatValue());
			}
		}
		if (getAttributes().getRef_genome() != null) {
			bvs.add("Ref. genome: " + getAttributes().getRef_genome());
		}
		if (getAttributes().getRef_seq() != null) {
			bvs.add("Ref. sequence: " + getAttributes().getRef_seq());
		}
		if (getAttributes().getRef_allele() != null) {
			bvs.add("Ref. allele: " + getAttributes().getRef_allele());
		}
		if (getAttributes().getTumor_seq_allele_1() != null) {
			bvs.add("Tumor sequence allele 1: " + getAttributes().getTumor_seq_allele_1());
		}
		if (getAttributes().getTumor_seq_allele_2() != null) {
			bvs.add("Tumor sequence allele 2: " + getAttributes().getTumor_seq_allele_2());
		}
		if (getAttributes().getDbsnp_rs() != null) {
			bvs.add("dbSNP RS: " + getAttributes().getDbsnp_rs());
		}
		if (getAttributes().getDbsnp_id() != null) {
			bvs.add("dbSNP ID: " + getAttributes().getDbsnp_id());
		}
		if (getAttributes().getFilter() != null) {
			bvs.add("Filter: " + getAttributes().getFilter());
		}
		if (getAttributes().getConfidence() != null) {
			bvs.add("Confidence: " + getAttributes().getConfidence());
		}
		if (getAttributes().getClinvar_traits() != null) {
			bvs.add("ClinVar Traits: " + getAttributes().getClinvar_traits());
		}
		if (getAttributes().getVariant_classification() != null) {
			bvs.add("Variant Classification: " + getAttributes().getVariant_classification());
		}
		if (getAttributes().getConsequence() != null) {
			bvs.add("Consequence: " + getAttributes().getConsequence());
		}
		if (getAttributes().getBp_genes() != null) {
			bvs.add("BP Genes: " + getAttributes().getBp_genes());
		}
		return bvs;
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

	public EvidenceLevel getEvidence_level() {
		return evidence_level;
	}

	public void setEvidence_level(EvidenceLevel evidence_level) {
		this.evidence_level = evidence_level;
	}

	public GeneAttributes getAttributes() {
		return attributes;
	}

	public void setAttributes(GeneAttributes attributes) {
		this.attributes = attributes;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(id, pid, biosample_id, gene, type,
						gene_nr, gene_partner != null ? gene_partner : new ArrayList<>(),
						gene_fusion != null ? gene_fusion : new ArrayList<>(), partner_nr, fusion_nr,
						transcripts != null ? transcripts : new ArrayList<>(),
						chrom,
						start_position, end_position, length, variant_on_gene,
						variant_on_protein, pathways != null ? pathways : new ArrayList<>(),
						effects != null ? effects : new ArrayList<>(),
						drugs != null ? drugs : new ArrayList<>(),
						knowledgebases != null ? knowledgebases : new ArrayList<>(),
						evidence_level != null ? evidence_level.hashCode() : 0, score,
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
			KC_GenomicData s = (KC_GenomicData) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	public String getIdentifier() {
		return this.id + this.biosample_id + this.type + this.gene + (this.fusion_nr != null
				? this.fusion_nr : "");
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		KC_GenomicData clone = (KC_GenomicData) super.clone();

		ArrayList<KC_GenomicData> partner_fusions = new ArrayList<>();
		for (KC_GenomicData partner_fusion : getPartner_fusion()) {
			partner_fusions.add((KC_GenomicData) partner_fusion.clone());
		}
		clone.setPartner_fusion(partner_fusions);

		ArrayList<KC_GenomicData> partner_genes = new ArrayList<>();
		for (KC_GenomicData partner_gene : getPartner_gene()) {
			partner_genes.add((KC_GenomicData) partner_gene.clone());
		}
		clone.setPartner_gene(partner_genes);

		clone.setAttributes(getAttributes().clone());
		clone.setEvidence_level(getEvidence_level().clone());

		return clone;
	}

	public Boolean getBiomarker() {
		return biomarker != null ? biomarker : false;
	}

	public void setBiomarker(Boolean biomarker) {
		this.biomarker = biomarker;
	}

	public float getScoreFloat() {
		return score != null ? score.floatValue() : 0.0F;
	}

	public List<KC_GenomicData> getPartner_gene() {
		return partner_gene;
	}

	public void setPartner_gene(List<KC_GenomicData> partner_gene) {
		this.partner_gene = partner_gene;
	}

	public List<KC_GenomicData> getPartner_fusion() {
		return partner_fusion;
	}

	public void setPartner_fusion(List<KC_GenomicData> partner_fusion) {
		this.partner_fusion = partner_fusion;
	}

	public float getScoreRounded() {
		return score != null ? score.setScale(2, RoundingMode.HALF_UP).floatValue() : 0.0F;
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

	public String getBiosample_id() {
		return biosample_id;
	}

	public void setBiosample_id(String biosample_id) {
		this.biosample_id = biosample_id;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getGene_nr() {
		return gene_nr;
	}

	public void setGene_nr(String gene_nr) {
		this.gene_nr = gene_nr;
	}

	public List<String> getGene_partner() {
		if (gene_partner != null) {
			gene_partner.sort(null);
		} else {
			gene_partner = new ArrayList<>();
		}
		return gene_partner;
	}

	public void setGene_partner(List<String> gene_partner) {
		this.gene_partner = gene_partner;
	}

	public List<String> getGene_fusion() {
		if (gene_fusion != null) {
			gene_fusion.sort(null);
		} else {
			gene_fusion = new ArrayList<>();
		}
		return gene_fusion;
	}

	public void setGene_fusion(List<String> gene_fusion) {
		this.gene_fusion = gene_fusion;
	}

	public UUID getPartner_nr() {
		return partner_nr;
	}

	public void setPartner_nr(UUID partner_nr) {
		this.partner_nr = partner_nr;
	}

	public String getFusion_nr() {
		return fusion_nr;
	}

	public void setFusion_nr(String fusion_nr) {
		this.fusion_nr = fusion_nr;
	}

	public List<Transcript> getTranscripts() {
		if (transcripts != null) {
			transcripts = transcripts.stream().filter(Objects::nonNull).collect(Collectors.toList());
		} else {
			transcripts = new ArrayList<>();
		}
		Collections.sort(transcripts);
		return transcripts;
	}

	public void setTranscripts(List<Transcript> transcripts) {
		this.transcripts = transcripts;
	}

	public Transcript getCanonical_transcript() {
		return getTranscripts() != null && getTranscripts().size() > 0 ? getTranscripts().get(0) : null;
	}


	public String getChrom() {
		return chrom;
	}

	public void setChrom(String chrom) {
		this.chrom = chrom;
	}

	public Integer getStart_position() {
		return start_position;
	}

	public void setStart_position(Integer start_position) {
		this.start_position = start_position;
	}

	public Integer getEnd_position() {
		return end_position;
	}

	public void setEnd_position(Integer end_position) {
		this.end_position = end_position;
	}

	public Integer getLength() {
		return length;
	}

	public void setLength(Integer length) {
		this.length = length;
	}

	public String getVariant_on_gene() {
		return variant_on_gene;
	}

	public void setVariant_on_gene(String variant_on_gene) {
		this.variant_on_gene = variant_on_gene;
	}

	public String getVariant_on_protein() {
		return variant_on_protein;
	}

	public void setVariant_on_protein(String variant_on_protein) {
		this.variant_on_protein = variant_on_protein;
	}

	public List<String> getPathways() {
		if (pathways != null) {
			pathways.sort(null);
		} else {
			pathways = new ArrayList<>();
		}
		return pathways;
	}

	public void setPathways(List<String> pathways) {
		this.pathways = pathways;
	}

	public List<String> getEffects() {
		if (effects != null) {
			effects.sort(null);
		} else {
			effects = new ArrayList<>();
		}
		return effects;
	}

	public void setEffects(List<String> effects) {
		this.effects = effects;
	}

	public List<String> getDrugs() {
		if (drugs != null) {
			drugs.sort(null);
		} else {
			drugs = new ArrayList<>();
		}
		return drugs;
	}

	public void setDrugs(List<String> drugs) {
		this.drugs = drugs;
	}

	public List<String> getKnowledgebases() {
		if (knowledgebases != null) {
			knowledgebases.sort(null);
		} else {
			knowledgebases = new ArrayList<>();
		}
		return knowledgebases;
	}

	public void setKnowledgebases(List<String> knowledgebases) {
		this.knowledgebases = knowledgebases;
	}

	public BigDecimal getScore() {
		return score;
	}

	public void setScore(BigDecimal score) {
		this.score = score;
	}

	public String getFusionPartnerAsString() {
		return StringUtils.join(getGene_fusion(), ", ");
	}

	@Override
	public int compareTo(KC_GenomicData o) {
		if (getScore() == null || o.getScore() == null) {
			return 0;
		}
		return o.getScore().compareTo(getScore());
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
}
