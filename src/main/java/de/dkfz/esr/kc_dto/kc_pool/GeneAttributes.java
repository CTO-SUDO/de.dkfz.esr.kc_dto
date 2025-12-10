package de.dkfz.esr.kc_dto.kc_pool;



import com.google.gson.JsonObject;
import de.dkfz.esr.json_library.GsonClass;
import java.math.BigDecimal;

public class GeneAttributes extends GsonClass implements Cloneable {

	private String type;
	private String vaf;
	private BigDecimal maf;
	private String exonic_classification;
	private String base_ref;
	private String base_alt;
	private String vep_most_severe_consequence;
	private String charger_score;
	private String charger_summary;
	private String clinvar_pathogenicity;
	private String all_functional_consensus;
	private String cadd_phred;
	private String impact;
	private String charger_classification;
	private String rna_variant_expression;
	private String max_gnom_ad_af;
	private String acmg_classification;
	private String classification;
	private Integer breakpoint;
	private Integer reads;
	private String sv_type;
	private String cnv_type;
	private Integer focal_event;
	private Integer ploidy;
	private BigDecimal tcn_ploidy_ratio;
	private BigDecimal tcn;
	private BigDecimal foldchange;
	private BigDecimal zscore;
	private BigDecimal rpkm;
	private Integer rank;
	private String reference_cohort;
	private Integer event_score;
	private String direct_fusion_candidates;
	private Integer event_size;
	private String pipeline;
	private String position_gene_1;
	private String position_gene_2;
	private Integer gene_nr;
	private String cancer_gene_1;
	private String cancer_gene_2;
	private String direct_fusion_candidates_both_cancer;
	private BigDecimal tumor_dna_af;
	private BigDecimal control_dna_af;
	private BigDecimal tumor_rna_af;
	private String gene_1;
	private String gene_2;
	private String ref_genome;
	private String ref_seq;
	private String ref_allele;
	private String tumor_seq_allele_1;
	private String tumor_seq_allele_2;
	private String dbsnp_rs;

	private Integer n_depth;
	private Integer t_depth;
	private String protein_position;
	private String codons;
	private String strand;

	private String dbsnp_id;
	private String filter;
	private Integer confidence;
	private String clinvar_traits;
	private String variant_classification;
	private String consequence;
	private String bp_genes;

	public GeneAttributes(String type, String vaf, BigDecimal maf, String exonic_classification,
			String base_ref, String base_alt, String vep_most_severe_consequence, String charger_score,
			String charger_summary, String clinvar_pathogenicity, String all_functional_consensus,
			String cadd_phred, String impact, String charger_classification,
			String rna_variant_expression,
			String max_gnom_ad_af, String acmg_classification, String classification, Integer breakpoint,
			Integer reads, String svtype, String cnvtype, Integer focal_event, Integer ploidy,
			BigDecimal tcn_ploidy_ratio, BigDecimal tcn, BigDecimal foldchange, BigDecimal zscore,
			BigDecimal rpkm, Integer rank, String reference_cohort, Integer event_score,
			String direct_fusion_candidates, Integer event_size, String pipeline, String position_gene_1,
			String position_gene_2, Integer gene_nr, String cancer_gene_1, String cancer_gene_2,
			String direct_fusion_candidates_both_cancer, BigDecimal tumor_dna_af,
			BigDecimal control_dna_af,
			BigDecimal tumor_rna_af, String gene_1, String gene_2, String ref_genome, String ref_seq,
			String ref_allele, String tumor_seq_allele_1, String tumor_seq_allele_2, String dbsnp_rs,
			Integer n_depth, Integer t_depth, String protein_position, String codons, String strand,
			String dbsnp_id, String filter, Integer confidence, String clinvar_traits,
			String variant_classification, String consequence, String bp_genes) {
		this.type = type;
		this.vaf = vaf;
		this.maf = maf;
		this.exonic_classification = exonic_classification;
		this.base_ref = base_ref;
		this.base_alt = base_alt;
		this.vep_most_severe_consequence = vep_most_severe_consequence;
		this.charger_score = charger_score;
		this.charger_summary = charger_summary;
		this.clinvar_pathogenicity = clinvar_pathogenicity;
		this.all_functional_consensus = all_functional_consensus;
		this.cadd_phred = cadd_phred;
		this.impact = impact;
		this.charger_classification = charger_classification;
		this.rna_variant_expression = rna_variant_expression;
		this.max_gnom_ad_af = max_gnom_ad_af;
		this.acmg_classification = acmg_classification;
		this.classification = classification;
		this.breakpoint = breakpoint;
		this.reads = reads;
		this.sv_type = svtype;
		this.cnv_type = cnvtype;
		this.focal_event = focal_event;
		this.ploidy = ploidy;
		this.tcn_ploidy_ratio = tcn_ploidy_ratio;
		this.tcn = tcn;
		this.foldchange = foldchange;
		this.zscore = zscore;
		this.rpkm = rpkm;
		this.rank = rank;
		this.reference_cohort = reference_cohort;
		this.event_score = event_score;
		this.direct_fusion_candidates = direct_fusion_candidates;
		this.event_size = event_size;
		this.pipeline = pipeline;
		this.position_gene_1 = position_gene_1;
		this.position_gene_2 = position_gene_2;
		this.gene_nr = gene_nr;
		this.cancer_gene_1 = cancer_gene_1;
		this.cancer_gene_2 = cancer_gene_2;
		this.direct_fusion_candidates_both_cancer = direct_fusion_candidates_both_cancer;
		this.tumor_dna_af = tumor_dna_af;
		this.control_dna_af = control_dna_af;
		this.tumor_rna_af = tumor_rna_af;
		this.gene_1 = gene_1;
		this.gene_2 = gene_2;
		this.ref_genome = ref_genome;
		this.ref_seq = ref_seq;
		this.ref_allele = ref_allele;
		this.tumor_seq_allele_1 = tumor_seq_allele_1;
		this.tumor_seq_allele_2 = tumor_seq_allele_2;
		this.dbsnp_rs = dbsnp_rs;
		this.n_depth = n_depth;
		this.t_depth = t_depth;
		this.protein_position = protein_position;
		this.codons = codons;
		this.strand = strand;
		this.dbsnp_id = dbsnp_id;
		this.filter = filter;
		this.confidence = confidence;
		this.clinvar_traits = clinvar_traits;
		this.variant_classification = variant_classification;
		this.consequence = consequence;
		this.bp_genes = bp_genes;
	}

	public GeneAttributes(String type, String vaf, BigDecimal maf, String exonic_classification,
			String base_ref, String base_alt, String vep_most_severe_consequence, String charger_score,
			String charger_summary, String clinvar_pathogenicity, String all_functional_consensus,
			String cadd_phred, String impact, String charger_classification,
			String rna_variant_expression,
			String max_gnom_ad_af, String acmg_classification, String classification, Integer breakpoint,
			Integer reads, String svtype, String cnvtype, Integer focal_event, Integer ploidy,
			BigDecimal tcn_ploidy_ratio, BigDecimal tcn, BigDecimal foldchange, BigDecimal zscore,
			BigDecimal rpkm, Integer rank, String reference_cohort, Integer event_score,
			String direct_fusion_candidates, Integer event_size, String pipeline, String position_gene_1,
			String position_gene_2, Integer gene_nr, String cancer_gene_1, String cancer_gene_2,
			String direct_fusion_candidates_both_cancer, BigDecimal tumor_dna_af,
			BigDecimal control_dna_af,
			BigDecimal tumor_rna_af, String gene_1, String gene_2, String ref_genome, String ref_seq,
			String ref_allele, String tumor_seq_allele_1, String tumor_seq_allele_2, String dbsnp_rs,
			Integer n_depth, Integer t_depth, String protein_position, String codons, String strand) {
		this.type = type;
		this.vaf = vaf;
		this.maf = maf;
		this.exonic_classification = exonic_classification;
		this.base_ref = base_ref;
		this.base_alt = base_alt;
		this.vep_most_severe_consequence = vep_most_severe_consequence;
		this.charger_score = charger_score;
		this.charger_summary = charger_summary;
		this.clinvar_pathogenicity = clinvar_pathogenicity;
		this.all_functional_consensus = all_functional_consensus;
		this.cadd_phred = cadd_phred;
		this.impact = impact;
		this.charger_classification = charger_classification;
		this.rna_variant_expression = rna_variant_expression;
		this.max_gnom_ad_af = max_gnom_ad_af;
		this.acmg_classification = acmg_classification;
		this.classification = classification;
		this.breakpoint = breakpoint;
		this.reads = reads;
		this.sv_type = svtype;
		this.cnv_type = cnvtype;
		this.focal_event = focal_event;
		this.ploidy = ploidy;
		this.tcn_ploidy_ratio = tcn_ploidy_ratio;
		this.tcn = tcn;
		this.foldchange = foldchange;
		this.zscore = zscore;
		this.rpkm = rpkm;
		this.rank = rank;
		this.reference_cohort = reference_cohort;
		this.event_score = event_score;
		this.direct_fusion_candidates = direct_fusion_candidates;
		this.event_size = event_size;
		this.pipeline = pipeline;
		this.position_gene_1 = position_gene_1;
		this.position_gene_2 = position_gene_2;
		this.gene_nr = gene_nr;
		this.cancer_gene_1 = cancer_gene_1;
		this.cancer_gene_2 = cancer_gene_2;
		this.direct_fusion_candidates_both_cancer = direct_fusion_candidates_both_cancer;
		this.tumor_dna_af = tumor_dna_af;
		this.control_dna_af = control_dna_af;
		this.tumor_rna_af = tumor_rna_af;
		this.gene_1 = gene_1;
		this.gene_2 = gene_2;
		this.ref_genome = ref_genome;
		this.ref_seq = ref_seq;
		this.ref_allele = ref_allele;
		this.tumor_seq_allele_1 = tumor_seq_allele_1;
		this.tumor_seq_allele_2 = tumor_seq_allele_2;
		this.dbsnp_rs = dbsnp_rs;
		this.n_depth = n_depth;
		this.t_depth = t_depth;
		this.protein_position = protein_position;
		this.codons = codons;
		this.strand = strand;
	}

	public GeneAttributes(String type, String vaf, BigDecimal maf, String exonic_classification,
			String base_ref, String base_alt, String vep_most_severe_consequence, String charger_score,
			String charger_summary, String clinvar_pathogenicity, String all_functional_consensus,
			String cadd_phred, String impact, String charger_classification,
			String rna_variant_expression,
			String max_gnom_ad_af, String acmg_classification, String classification, Integer breakpoint,
			Integer reads, String svtype, String cnvtype, Integer focal_event, Integer ploidy,
			BigDecimal tcn_ploidy_ratio, BigDecimal tcn, BigDecimal foldchange, BigDecimal zscore,
			BigDecimal rpkm, Integer rank, String reference_cohort, Integer event_score,
			String direct_fusion_candidates, Integer event_size, String pipeline, String position_gene_1,
			String position_gene_2, Integer gene_nr, String cancer_gene_1, String cancer_gene_2,
			String direct_fusion_candidates_both_cancer, BigDecimal tumor_dna_af,
			BigDecimal control_dna_af,
			BigDecimal tumor_rna_af, String gene_1, String gene_2) {
		this.type = type;
		this.vaf = vaf;
		this.maf = maf;
		this.exonic_classification = exonic_classification;
		this.base_ref = base_ref;
		this.base_alt = base_alt;
		this.vep_most_severe_consequence = vep_most_severe_consequence;
		this.charger_score = charger_score;
		this.charger_summary = charger_summary;
		this.clinvar_pathogenicity = clinvar_pathogenicity;
		this.all_functional_consensus = all_functional_consensus;
		this.cadd_phred = cadd_phred;
		this.impact = impact;
		this.charger_classification = charger_classification;
		this.rna_variant_expression = rna_variant_expression;
		this.max_gnom_ad_af = max_gnom_ad_af;
		this.acmg_classification = acmg_classification;
		this.classification = classification;
		this.breakpoint = breakpoint;
		this.reads = reads;
		this.sv_type = svtype;
		this.cnv_type = cnvtype;
		this.focal_event = focal_event;
		this.ploidy = ploidy;
		this.tcn_ploidy_ratio = tcn_ploidy_ratio;
		this.tcn = tcn;
		this.foldchange = foldchange;
		this.zscore = zscore;
		this.rpkm = rpkm;
		this.rank = rank;
		this.reference_cohort = reference_cohort;
		this.event_score = event_score;
		this.direct_fusion_candidates = direct_fusion_candidates;
		this.event_size = event_size;
		this.pipeline = pipeline;
		this.position_gene_1 = position_gene_1;
		this.position_gene_2 = position_gene_2;
		this.gene_nr = gene_nr;
		this.cancer_gene_1 = cancer_gene_1;
		this.cancer_gene_2 = cancer_gene_2;
		this.direct_fusion_candidates_both_cancer = direct_fusion_candidates_both_cancer;
		this.tumor_dna_af = tumor_dna_af;
		this.control_dna_af = control_dna_af;
		this.tumor_rna_af = tumor_rna_af;
		this.gene_1 = gene_1;
		this.gene_2 = gene_2;
	}

	public GeneAttributes() {
	}

	public GeneAttributes(JsonObject alterations) {
		if (alterations.get("type") != null) {
			this.type = alterations.get("type").getAsString();
		}
		if (alterations.get("vaf") != null) {
			this.vaf = alterations.get("vaf").getAsString();
		}
		if (alterations.get("maf") != null) {
			this.maf = alterations.get("maf").getAsBigDecimal();
		}
		if (alterations.get("exonic_classification") != null) {
			this.exonic_classification = alterations.get("exonic_classification").getAsString();
		}
		if (alterations.get("base_ref") != null) {
			this.base_ref = alterations.get("base_ref").getAsString();
		}
		if (alterations.get("base_alt") != null) {
			this.base_alt = alterations.get("base_alt").getAsString();
		}
		if (alterations.get("vep_most_severe_consequence") != null) {
			this.vep_most_severe_consequence = alterations.get("vep_most_severe_consequence")
					.getAsString();
		}
		if (alterations.get("charger_score") != null) {
			this.charger_score = alterations.get("charger_score").getAsString();
		}
		if (alterations.get("charger_summary") != null) {
			this.charger_summary = alterations.get("charger_summary").getAsString();
		}
		if (alterations.get("clinvar_pathogenicity") != null) {
			this.clinvar_pathogenicity = alterations.get("clinvar_pathogenicity").getAsString();
		}
		if (alterations.get("all_functional_consensus") != null) {
			this.all_functional_consensus = alterations.get("all_functional_consensus").getAsString();
		}
		if (alterations.get("cadd_phred") != null) {
			this.cadd_phred = alterations.get("cadd_phred").getAsString();
		}
		if (alterations.get("impact") != null) {
			this.impact = alterations.get("impact").getAsString();
		}
		if (alterations.get("charger_classification") != null) {
			this.charger_classification = alterations.get("charger_classification").getAsString();
		}
		if (alterations.get("rna_variant_expression") != null) {
			this.rna_variant_expression = alterations.get("rna_variant_expression").getAsString();
		}
		if (alterations.get("acmg_classification") != null) {
			this.acmg_classification = alterations.get("acmg_classification").getAsString();
		}
		if (alterations.get("max_gnom_ad_af") != null) {
			this.max_gnom_ad_af = alterations.get("max_gnom_ad_af").getAsString();
		}
		if (alterations.get("classification") != null) {
			this.classification = alterations.get("classification").getAsString();
		}
		if (alterations.get("breakpoint") != null) {
			if (alterations.get("breakpoint").getAsString().contains(":")) {
				this.breakpoint = Integer.valueOf(
						alterations.get("breakpoint").getAsString().split(":")[1]);
			} else {
				this.breakpoint = alterations.get("breakpoint").getAsInt();
			}
		}
		if (alterations.get("reads") != null) {
			this.reads = alterations.get("reads").getAsInt();
		}
		if (alterations.get("sv_type") != null) {
			this.sv_type = alterations.get("sv_type").getAsString();
		}
		if (alterations.get("cnv_type") != null) {
			this.cnv_type = alterations.get("cnv_type").getAsString();
		}
		if (alterations.get("focal_event") != null) {
			this.focal_event = alterations.get("focal_event").getAsInt();
		}
		if (alterations.get("ploidy") != null) {
			this.ploidy = alterations.get("ploidy").getAsInt();
		}
		if (alterations.get("tcn_ploidy_ratio") != null) {
			this.tcn_ploidy_ratio = alterations.get("tcn_ploidy_ratio").getAsBigDecimal();
		}
		if (alterations.get("tcn") != null) {
			this.tcn = alterations.get("tcn").getAsBigDecimal();
		}
		if (alterations.get("fold_change") != null) {
			this.foldchange = alterations.get("fold_change").getAsBigDecimal();
		}
		if (alterations.get("foldchange") != null) {
			this.foldchange = alterations.get("foldchange").getAsBigDecimal();
		}
		if (alterations.get("zscore") != null) {
			this.zscore = alterations.get("zscore").getAsBigDecimal();
		}
		if (alterations.get("z_score") != null) {
			this.zscore = alterations.get("z_score").getAsBigDecimal();
		}
		if (alterations.get("rpkm") != null) {
			this.rpkm = alterations.get("rpkm").getAsBigDecimal();
		}
		if (alterations.get("expression") != null) {
			this.rpkm = alterations.get("expression").getAsBigDecimal();
		}
		if (alterations.get("rank") != null) {
			this.rank = alterations.get("rank").getAsInt();
		}
		if (alterations.get("rpkm_rank") != null) {
			this.rank = alterations.get("rpkm_rank").getAsInt();
		}
		if (alterations.get("reference_cohort") != null) {
			this.reference_cohort = alterations.get("reference_cohort").getAsString();
		}
		if (alterations.get("event_score") != null) {
			this.event_score = alterations.get("event_score").getAsInt();
		}
		if (alterations.get("direct_fusion_candidates") != null) {
			this.direct_fusion_candidates = alterations.get("direct_fusion_candidates").getAsString();
		}
		if (alterations.get("event_size") != null) {
			this.event_size = alterations.get("event_size").getAsInt();
		}
		if (alterations.get("pipeline") != null) {
			this.pipeline = alterations.get("pipeline").getAsString();
		}
		if (alterations.get("position_gene_1") != null) {
			this.position_gene_1 = alterations.get("position_gene_1").getAsString();
		}
		if (alterations.get("position_gene_2") != null) {
			this.position_gene_2 = alterations.get("position_gene_2").getAsString();
		}
		if (alterations.get("cancer_gene_1") != null) {
			this.cancer_gene_1 = alterations.get("cancer_gene_1").getAsString();
		}
		if (alterations.get("gene_number") != null) {
			this.gene_nr = Integer.valueOf(alterations.get("gene_number").getAsString().split(" ")[1]);
		}
		if (alterations.get("cancer_gene_2") != null) {
			this.cancer_gene_2 = alterations.get("cancer_gene_2").getAsString();
		}
		if (alterations.get("direct_fusion_candidates_both_cancer") != null) {
			this.direct_fusion_candidates_both_cancer = alterations.get(
					"direct_fusion_candidates_both_cancer").getAsString();
		}
		if (alterations.get("tumor_dna_af") != null) {
			this.tumor_dna_af = alterations.get("tumor_dna_af").getAsBigDecimal();
		}
		if (alterations.get("control_dna_af") != null) {
			this.control_dna_af = alterations.get("control_dna_af").getAsBigDecimal();
		}
		if (alterations.get("tumor_rna_af") != null) {
			this.tumor_rna_af = alterations.get("tumor_rna_af").getAsBigDecimal();
		}
		if (alterations.get("gene_1") != null) {
			this.gene_1 = alterations.get("gene_1").getAsString();
		}
		if (alterations.get("gene_2") != null) {
			this.gene_2 = alterations.get("gene_2").getAsString();
		}
		if (alterations.get("ref_genome") != null) {
			this.ref_genome = alterations.get("ref_genome").getAsString();
		}
		if (alterations.get("ref_allele") != null) {
			this.ref_allele = alterations.get("ref_allele").getAsString();
		}
		if (alterations.get("ref_seq") != null) {
			this.ref_seq = alterations.get("ref_seq").getAsString();
		}
		if (alterations.get("tumor_seq_allele_1") != null) {
			this.tumor_seq_allele_1 = alterations.get("tumor_seq_allele_1").getAsString();
		}
		if (alterations.get("tumor_seq_allele_2") != null) {
			this.tumor_seq_allele_2 = alterations.get("tumor_seq_allele_2").getAsString();
		}
		if (alterations.get("dbsnp_rs") != null) {
			this.dbsnp_rs = alterations.get("dbsnp_rs").getAsString();
		}
	}

	public GeneAttributes(String type, String vaf, BigDecimal maf, String exonic_classification,
			String base_ref, String base_alt, String vep_most_severe_consequence, String charger_score,
			String charger_summary, String clinvar_pathogenicity, String all_functional_consensus,
			String cadd_phred, String impact, String charger_classification,
			String rna_variant_expression,
			String max_gnom_ad_af, String acmg_classification, String classification, Integer breakpoint,
			Integer reads, String svtype, String cnvtype, Integer focal_event, Integer ploidy,
			BigDecimal tcn_ploidy_ratio, BigDecimal tcn, BigDecimal foldchange, BigDecimal zscore,
			BigDecimal rpkm, Integer rank, String reference_cohort, Integer event_score,
			String direct_fusion_candidates, Integer event_size, String pipeline, String position_gene_1,
			String position_gene_2, Integer gene_nr, String cancer_gene_1, String cancer_gene_2,
			String direct_fusion_candidates_both_cancer, BigDecimal tumor_dna_af,
			BigDecimal control_dna_af,
			BigDecimal tumor_rna_af, String gene_1, String gene_2, String ref_genome, String ref_seq,
			String ref_allele, String tumor_seq_allele_1, String tumor_seq_allele_2, String dbsnp_rs) {
		this.type = type;
		this.vaf = vaf;
		this.maf = maf;
		this.exonic_classification = exonic_classification;
		this.base_ref = base_ref;
		this.base_alt = base_alt;
		this.vep_most_severe_consequence = vep_most_severe_consequence;
		this.charger_score = charger_score;
		this.charger_summary = charger_summary;
		this.clinvar_pathogenicity = clinvar_pathogenicity;
		this.all_functional_consensus = all_functional_consensus;
		this.cadd_phred = cadd_phred;
		this.impact = impact;
		this.charger_classification = charger_classification;
		this.rna_variant_expression = rna_variant_expression;
		this.max_gnom_ad_af = max_gnom_ad_af;
		this.acmg_classification = acmg_classification;
		this.classification = classification;
		this.breakpoint = breakpoint;
		this.reads = reads;
		this.sv_type = svtype;
		this.cnv_type = cnvtype;
		this.focal_event = focal_event;
		this.ploidy = ploidy;
		this.tcn_ploidy_ratio = tcn_ploidy_ratio;
		this.tcn = tcn;
		this.foldchange = foldchange;
		this.zscore = zscore;
		this.rpkm = rpkm;
		this.rank = rank;
		this.reference_cohort = reference_cohort;
		this.event_score = event_score;
		this.direct_fusion_candidates = direct_fusion_candidates;
		this.event_size = event_size;
		this.pipeline = pipeline;
		this.position_gene_1 = position_gene_1;
		this.position_gene_2 = position_gene_2;
		this.gene_nr = gene_nr;
		this.cancer_gene_1 = cancer_gene_1;
		this.cancer_gene_2 = cancer_gene_2;
		this.direct_fusion_candidates_both_cancer = direct_fusion_candidates_both_cancer;
		this.tumor_dna_af = tumor_dna_af;
		this.control_dna_af = control_dna_af;
		this.tumor_rna_af = tumor_rna_af;
		this.gene_1 = gene_1;
		this.gene_2 = gene_2;
		this.ref_genome = ref_genome;
		this.ref_seq = ref_seq;
		this.ref_allele = ref_allele;
		this.tumor_seq_allele_1 = tumor_seq_allele_1;
		this.tumor_seq_allele_2 = tumor_seq_allele_2;
		this.dbsnp_rs = dbsnp_rs;
	}

	public String getDbsnp_id() {
		return dbsnp_id;
	}

	public void setDbsnp_id(String dbsnp_id) {
		this.dbsnp_id = dbsnp_id;
	}

	public String getFilter() {
		return filter;
	}

	public void setFilter(String filter) {
		this.filter = filter;
	}

	public Integer getConfidence() {
		return confidence;
	}

	public void setConfidence(Integer confidence) {
		this.confidence = confidence;
	}

	public String getClinvar_traits() {
		return clinvar_traits;
	}

	public void setClinvar_traits(String clinvar_traits) {
		this.clinvar_traits = clinvar_traits;
	}

	public String getVariant_classification() {
		return variant_classification;
	}

	public void setVariant_classification(String variant_classification) {
		this.variant_classification = variant_classification;
	}

	public String getConsequence() {
		return consequence;
	}

	public void setConsequence(String consequence) {
		this.consequence = consequence;
	}

	public String getBp_genes() {
		return bp_genes;
	}

	public void setBp_genes(String bp_genes) {
		this.bp_genes = bp_genes;
	}

	public Integer getN_depth() {
		return n_depth;
	}

	public void setN_depth(Integer n_depth) {
		this.n_depth = n_depth;
	}

	public Integer getT_depth() {
		return t_depth;
	}

	public void setT_depth(Integer t_depth) {
		this.t_depth = t_depth;
	}

	public String getProtein_position() {
		return protein_position;
	}

	public void setProtein_position(String protein_position) {
		this.protein_position = protein_position;
	}

	public String getCodons() {
		return codons;
	}

	public void setCodons(String codons) {
		this.codons = codons;
	}

	public String getStrand() {
		return strand;
	}

	public void setStrand(String strand) {
		this.strand = strand;
	}

	public String getRef_genome() {
		return ref_genome;
	}

	public void setRef_genome(String ref_genome) {
		this.ref_genome = ref_genome;
	}

	public String getRef_seq() {
		return ref_seq;
	}

	public void setRef_seq(String ref_seq) {
		this.ref_seq = ref_seq;
	}

	public String getRef_allele() {
		return ref_allele;
	}

	public void setRef_allele(String ref_allele) {
		this.ref_allele = ref_allele;
	}

	public String getTumor_seq_allele_1() {
		return tumor_seq_allele_1;
	}

	public void setTumor_seq_allele_1(String tumor_seq_allele_1) {
		this.tumor_seq_allele_1 = tumor_seq_allele_1;
	}

	public String getTumor_seq_allele_2() {
		return tumor_seq_allele_2;
	}

	public void setTumor_seq_allele_2(String tumor_seq_allele_2) {
		this.tumor_seq_allele_2 = tumor_seq_allele_2;
	}

	public String getDbsnp_rs() {
		return dbsnp_rs;
	}

	public void setDbsnp_rs(String dbsnp_rs) {
		this.dbsnp_rs = dbsnp_rs;
	}

	public String getGene_1() {
		return gene_1;
	}

	public void setGene_1(String gene_1) {
		this.gene_1 = gene_1;
	}

	public String getGene_2() {
		return gene_2;
	}

	public void setGene_2(String gene_2) {
		this.gene_2 = gene_2;
	}

	public BigDecimal getTumor_dna_af() {
		return tumor_dna_af;
	}

	public void setTumor_dna_af(BigDecimal tumor_dna_af) {
		this.tumor_dna_af = tumor_dna_af;
	}

	public BigDecimal getControl_dna_af() {
		return control_dna_af;
	}

	public void setControl_dna_af(BigDecimal control_dna_af) {
		this.control_dna_af = control_dna_af;
	}

	public BigDecimal getTumor_rna_af() {
		return tumor_rna_af;
	}

	public void setTumor_rna_af(BigDecimal tumor_rna_af) {
		this.tumor_rna_af = tumor_rna_af;
	}

	public String getPipeline() {
		return pipeline;
	}

	public void setPipeline(String pipeline) {
		this.pipeline = pipeline;
	}

	public String getPosition_gene_1() {
		return position_gene_1;
	}

	public void setPosition_gene_1(String position_gene_1) {
		this.position_gene_1 = position_gene_1;
	}

	public String getPosition_gene_2() {
		return position_gene_2;
	}

	public void setPosition_gene_2(String position_gene_2) {
		this.position_gene_2 = position_gene_2;
	}

	public Integer getGene_nr() {
		return gene_nr;
	}

	public void setGene_nr(Integer gene_nr) {
		this.gene_nr = gene_nr;
	}

	public String getCancer_gene_1() {
		return cancer_gene_1;
	}

	public void setCancer_gene_1(String cancer_gene_1) {
		this.cancer_gene_1 = cancer_gene_1;
	}

	public String getCancer_gene_2() {
		return cancer_gene_2;
	}

	public void setCancer_gene_2(String cancer_gene_2) {
		this.cancer_gene_2 = cancer_gene_2;
	}

	public String getDirect_fusion_candidates_both_cancer() {
		return direct_fusion_candidates_both_cancer;
	}

	public void setDirect_fusion_candidates_both_cancer(
			String direct_fusion_candidates_both_cancer) {
		this.direct_fusion_candidates_both_cancer = direct_fusion_candidates_both_cancer;
	}

	public Integer getEvent_score() {
		return event_score;
	}

	public void setEvent_score(Integer event_score) {
		this.event_score = event_score;
	}

	public String getDirect_fusion_candidates() {
		return direct_fusion_candidates;
	}

	public void setDirect_fusion_candidates(String direct_fusion_candidates) {
		this.direct_fusion_candidates = direct_fusion_candidates;
	}

	public Integer getEvent_size() {
		return event_size;
	}

	public void setEvent_size(Integer event_size) {
		this.event_size = event_size;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getReference_cohort() {
		return reference_cohort;
	}

	public void setReference_cohort(String reference_cohort) {
		this.reference_cohort = reference_cohort;
	}

	@Override
	public GeneAttributes clone() throws CloneNotSupportedException {
		return (GeneAttributes) super.clone();
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getVaf() {
		return vaf;
	}

	public void setVaf(String vaf) {
		this.vaf = vaf;
	}

	public BigDecimal getMaf() {
		return maf;
	}

	public void setMaf(BigDecimal maf) {
		this.maf = maf;
	}

	public String getExonic_classification() {
		return exonic_classification;
	}

	public void setExonic_classification(String exonic_classification) {
		this.exonic_classification = exonic_classification;
	}

	public String getBase_ref() {
		return base_ref;
	}

	public void setBase_ref(String base_ref) {
		this.base_ref = base_ref;
	}

	public String getBase_alt() {
		return base_alt;
	}

	public void setBase_alt(String base_alt) {
		this.base_alt = base_alt;
	}

	public String getVep_most_severe_consequence() {
		return vep_most_severe_consequence;
	}

	public void setVep_most_severe_consequence(String vep_most_severe_consequence) {
		this.vep_most_severe_consequence = vep_most_severe_consequence;
	}

	public String getCharger_score() {
		return charger_score;
	}

	public void setCharger_score(String charger_score) {
		this.charger_score = charger_score;
	}

	public String getCharger_summary() {
		return charger_summary;
	}

	public void setCharger_summary(String charger_summary) {
		this.charger_summary = charger_summary;
	}

	public String getClinvar_pathogenicity() {
		return clinvar_pathogenicity;
	}

	public void setClinvar_pathogenicity(String clinvar_pathogenicity) {
		this.clinvar_pathogenicity = clinvar_pathogenicity;
	}

	public String getAll_functional_consensus() {
		return all_functional_consensus;
	}

	public void setAll_functional_consensus(String all_functional_consensus) {
		this.all_functional_consensus = all_functional_consensus;
	}

	public String getCadd_phred() {
		return cadd_phred;
	}

	public void setCadd_phred(String cadd_phred) {
		this.cadd_phred = cadd_phred;
	}

	public String getImpact() {
		return impact;
	}

	public void setImpact(String impact) {
		this.impact = impact;
	}

	public String getCharger_classification() {
		return charger_classification;
	}

	public void setCharger_classification(String charger_classification) {
		this.charger_classification = charger_classification;
	}

	public String getRna_variant_expression() {
		return rna_variant_expression;
	}

	public void setRna_variant_expression(String rna_variant_expression) {
		this.rna_variant_expression = rna_variant_expression;
	}

	public String getMax_gnom_ad_af() {
		return max_gnom_ad_af;
	}

	public void setMax_gnom_ad_af(String max_gnom_ad_af) {
		this.max_gnom_ad_af = max_gnom_ad_af;
	}

	public String getAcmg_classification() {
		return acmg_classification;
	}

	public void setAcmg_classification(String acmg_classification) {
		this.acmg_classification = acmg_classification;
	}

	public String getClassification() {
		return classification;
	}

	public void setClassification(String classification) {
		this.classification = classification;
	}

	public Integer getBreakpoint() {
		return breakpoint;
	}

	public void setBreakpoint(Integer breakpoint) {
		this.breakpoint = breakpoint;
	}

	public Integer getReads() {
		return reads;
	}

	public void setReads(Integer reads) {
		this.reads = reads;
	}

	public String getSv_type() {
		return sv_type;
	}

	public void setSv_type(String sv_type) {
		this.sv_type = sv_type;
	}

	public String getCnv_type() {
		return cnv_type;
	}

	public void setCnv_type(String cnv_type) {
		this.cnv_type = cnv_type;
	}

	public Integer getFocal_event() {
		return focal_event;
	}

	public void setFocal_event(Integer focal_event) {
		this.focal_event = focal_event;
	}

	public Integer getPloidy() {
		return ploidy;
	}

	public void setPloidy(Integer ploidy) {
		this.ploidy = ploidy;
	}

	public BigDecimal getTcn_ploidy_ratio() {
		return tcn_ploidy_ratio;
	}

	public void setTcn_ploidy_ratio(BigDecimal tcn_ploidy_ratio) {
		this.tcn_ploidy_ratio = tcn_ploidy_ratio;
	}

	public BigDecimal getTcn() {
		return tcn;
	}

	public void setTcn(BigDecimal tcn) {
		this.tcn = tcn;
	}

	public BigDecimal getFoldchange() {
		return foldchange;
	}

	public void setFoldchange(BigDecimal foldchange) {
		this.foldchange = foldchange;
	}

	public BigDecimal getZscore() {
		return zscore;
	}

	public void setZscore(BigDecimal zscore) {
		this.zscore = zscore;
	}

	public BigDecimal getRpkm() {
		return rpkm;
	}

	public void setRpkm(BigDecimal rpkm) {
		this.rpkm = rpkm;
	}
}
