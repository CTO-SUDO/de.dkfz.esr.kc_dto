package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;

public class JAXOverview {

	private int genes;
	private int molecular_profiles;
	private int variants;
	private int transcripts;
	private int references;
	private int clinical_trials;
	private int drug_classs;
	private int drugs;
	private int indications;
	private int therapys;
	private int efficacy_evidences;
	private int treatment_approachs;
	private int global_therapy_approval_status;
	private int clinical_trial_indications;
	private int clinical_trial_therapys;
	private int drug_drug_class;
	private int drug_therapys;
	private int gene_fusion_partners;
	private int molecular_profile_clinical_trials;
	private int molecular_profile_variants;
	private int reference_drugs;
	private int reference_efficacy_evidences;
	private int reference_genes;
	private int reference_therapys;
	private int reference_treatment_approachs;
	private int reference_variants;
	private int category_variant_memberships;
	private int clinical_trial_locations;
	private int clinical_trial_contacts;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public JAXOverview() {
	}

	public JAXOverview(int genes,
			int molecular_profiles,
			int variants,
			int transcripts,
			int references,
			int clinical_trials,
			int drug_classs,
			int drugs,
			int indications,
			int therapys,
			int efficacy_evidences,
			int treatment_approachs,
			int global_therapy_approval_status,
			int clinical_trial_indications,
			int clinical_trial_therapys,
			int drug_drug_class,
			int drug_therapys,
			int gene_fusion_partners,
			int molecular_profile_clinical_trials,
			int molecular_profile_variants,
			int reference_drugs,
			int reference_efficacy_evidences,
			int reference_genes,
			int reference_therapys,
			int reference_treatment_approachs,
			int reference_variants,
			int category_variant_memberships,
			int clinical_trial_locations,
			int clinical_trial_contacts, LocalDateTime date) {
		this.genes = genes;
		this.molecular_profiles = molecular_profiles;
		this.variants = variants;
		this.transcripts = transcripts;
		this.references = references;
		this.clinical_trials = clinical_trials;
		this.drug_classs = drug_classs;
		this.drugs = drugs;
		this.indications = indications;
		this.therapys = therapys;
		this.efficacy_evidences = efficacy_evidences;
		this.treatment_approachs = treatment_approachs;
		this.global_therapy_approval_status = global_therapy_approval_status;
		this.clinical_trial_indications = clinical_trial_indications;
		this.clinical_trial_therapys = clinical_trial_therapys;
		this.drug_drug_class = drug_drug_class;
		this.drug_therapys = drug_therapys;
		this.gene_fusion_partners = gene_fusion_partners;
		this.molecular_profile_clinical_trials = molecular_profile_clinical_trials;
		this.molecular_profile_variants = molecular_profile_variants;
		this.reference_drugs = reference_drugs;
		this.reference_efficacy_evidences = reference_efficacy_evidences;
		this.reference_genes = reference_genes;
		this.reference_therapys = reference_therapys;
		this.reference_treatment_approachs = reference_treatment_approachs;
		this.reference_variants = reference_variants;
		this.category_variant_memberships = category_variant_memberships;
		this.clinical_trial_locations = clinical_trial_locations;
		this.clinical_trial_contacts = clinical_trial_contacts;
		this.date = date;
	}

	public int getGenes() {
		return genes;
	}

	public void setGenes(int genes) {
		this.genes = genes;
	}

	public int getMolecular_profiles() {
		return molecular_profiles;
	}

	public void setMolecular_profiles(int molecular_profiles) {
		this.molecular_profiles = molecular_profiles;
	}

	public int getVariants() {
		return variants;
	}

	public void setVariants(int variants) {
		this.variants = variants;
	}

	public int getTranscripts() {
		return transcripts;
	}

	public void setTranscripts(int transcripts) {
		this.transcripts = transcripts;
	}

	public int getReferences() {
		return references;
	}

	public void setReferences(int references) {
		this.references = references;
	}

	public int getClinical_trials() {
		return clinical_trials;
	}

	public void setClinical_trials(int clinical_trials) {
		this.clinical_trials = clinical_trials;
	}

	public int getDrug_classs() {
		return drug_classs;
	}

	public void setDrug_classs(int drug_classs) {
		this.drug_classs = drug_classs;
	}

	public int getDrugs() {
		return drugs;
	}

	public void setDrugs(int drugs) {
		this.drugs = drugs;
	}

	public int getIndications() {
		return indications;
	}

	public void setIndications(int indications) {
		this.indications = indications;
	}

	public int getTherapys() {
		return therapys;
	}

	public void setTherapys(int therapys) {
		this.therapys = therapys;
	}

	public int getEfficacy_evidences() {
		return efficacy_evidences;
	}

	public void setEfficacy_evidences(int efficacy_evidences) {
		this.efficacy_evidences = efficacy_evidences;
	}

	public int getTreatment_approachs() {
		return treatment_approachs;
	}

	public void setTreatment_approachs(int treatment_approachs) {
		this.treatment_approachs = treatment_approachs;
	}

	public int getGlobal_therapy_approval_status() {
		return global_therapy_approval_status;
	}

	public void setGlobal_therapy_approval_status(int global_therapy_approval_status) {
		this.global_therapy_approval_status = global_therapy_approval_status;
	}

	public int getClinical_trial_indications() {
		return clinical_trial_indications;
	}

	public void setClinical_trial_indications(int clinical_trial_indications) {
		this.clinical_trial_indications = clinical_trial_indications;
	}

	public int getClinical_trial_therapys() {
		return clinical_trial_therapys;
	}

	public void setClinical_trial_therapys(int clinical_trial_therapys) {
		this.clinical_trial_therapys = clinical_trial_therapys;
	}

	public int getDrug_drug_class() {
		return drug_drug_class;
	}

	public void setDrug_drug_class(int drug_drug_class) {
		this.drug_drug_class = drug_drug_class;
	}

	public int getDrug_therapys() {
		return drug_therapys;
	}

	public void setDrug_therapys(int drug_therapys) {
		this.drug_therapys = drug_therapys;
	}

	public int getGene_fusion_partners() {
		return gene_fusion_partners;
	}

	public void setGene_fusion_partners(int gene_fusion_partners) {
		this.gene_fusion_partners = gene_fusion_partners;
	}

	public int getMolecular_profile_clinical_trials() {
		return molecular_profile_clinical_trials;
	}

	public void setMolecular_profile_clinical_trials(int molecular_profile_clinical_trials) {
		this.molecular_profile_clinical_trials = molecular_profile_clinical_trials;
	}

	public int getMolecular_profile_variants() {
		return molecular_profile_variants;
	}

	public void setMolecular_profile_variants(int molecular_profile_variants) {
		this.molecular_profile_variants = molecular_profile_variants;
	}

	public int getReference_drugs() {
		return reference_drugs;
	}

	public void setReference_drugs(int reference_drugs) {
		this.reference_drugs = reference_drugs;
	}

	public int getReference_efficacy_evidences() {
		return reference_efficacy_evidences;
	}

	public void setReference_efficacy_evidences(int reference_efficacy_evidences) {
		this.reference_efficacy_evidences = reference_efficacy_evidences;
	}

	public int getReference_genes() {
		return reference_genes;
	}

	public void setReference_genes(int reference_genes) {
		this.reference_genes = reference_genes;
	}

	public int getReference_therapys() {
		return reference_therapys;
	}

	public void setReference_therapys(int reference_therapys) {
		this.reference_therapys = reference_therapys;
	}

	public int getReference_treatment_approachs() {
		return reference_treatment_approachs;
	}

	public void setReference_treatment_approachs(int reference_treatment_approachs) {
		this.reference_treatment_approachs = reference_treatment_approachs;
	}

	public int getReference_variants() {
		return reference_variants;
	}

	public void setReference_variants(int reference_variants) {
		this.reference_variants = reference_variants;
	}

	public int getCategory_variant_memberships() {
		return category_variant_memberships;
	}

	public void setCategory_variant_memberships(int category_variant_memberships) {
		this.category_variant_memberships = category_variant_memberships;
	}

	public int getClinical_trial_locations() {
		return clinical_trial_locations;
	}

	public void setClinical_trial_locations(int clinical_trial_locations) {
		this.clinical_trial_locations = clinical_trial_locations;
	}

	public int getClinical_trial_contacts() {
		return clinical_trial_contacts;
	}

	public void setClinical_trial_contacts(int clinical_trial_contacts) {
		this.clinical_trial_contacts = clinical_trial_contacts;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}
}
