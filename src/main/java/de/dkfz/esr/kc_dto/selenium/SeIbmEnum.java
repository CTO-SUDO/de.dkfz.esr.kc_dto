package de.dkfz.esr.kc_dto.selenium;



public enum SeIbmEnum implements SeleniumEnum {

  ADDITIONAL_INFO_TABLE("se_ibm_additionalInfoTable"),
  ADDITIONAL_INFO_TABLE_EDIT("se_ibm_additionalInfoTable_edit"),
  BADGE_EDITED("se_ibm_edited"),
  BADGE_WARNING("se_ibm_warning"),
  BADGE_DANGER("se_ibm_danger"),
  BADGE_CONTAINER_PLOIDY("se_ibm_badgeContainer_ploidy"),
  BADGE_CONTAINER_HRD("se_ibm_badgeContainer_hrd"),
  BADGE_CONTAINER_LST("se_ibm_badgeContainer_lst"),
  BADGE_CONTAINER_TAI("se_ibm_badgeContainer_tai"),
  BADGE_CONTAINER_MSI("se_ibm_badgeContainer_msi"),
  BADGE_CONTAINER_PURITY("se_ibm_badgeContainer_purity"),
  BADGE_CONTAINER_RNA_QUALITY("se_ibm_badgeContainer_rnaQuality"),
  BIOMARKER_TABLE("se_ibm_biomarkerTable"),
  BIOMARKER_TABLE_EDIT("se_ibm_biomarkerTable_edit"),
  BIOMARKER_PROFILES_TABLE("se_ibm_biomarkerProfilesTable"),
  BIOMARKER_PROFILES_TABLE_EDIT("se_ibm_biomarkerProfilesTable_edit"),
  CARD("se_ibm_card"),
  COMMENT("se_ibm_comment"),
  MUTATIONAL_SIGNATURES_TABLE("se_ibm_mutSigTable"),
  QUALITY_PARAMETER_TABLE("se_ibm_qualityParameterTable"),
  QUALITY_PARAMETER_TABLE_EDIT("se_ibm_qualityParameterTable_edit"),
  ROW_BTN("se_ibm_rowBtn"),
  ROW_SELECT("se_ibm_row_select"),
  TIMESTAMP("se_ibm_timestamp"),
  USER("se_ibm_user"),
  VALUE("se_ibm_value"),
  VALUE_NA("se_ibm_valueNa"),
  VALUE_ALT_SCORE("se_ibm_altScoreValue"),
  VALUE_TELOMERE_CONTENT("se_ibm_telomereContentValue"),
  VALUE_ENTITY("se_ibm_entityValue"),
  VALUE_HRD("se_ibm_hrdValue"),
  VALUE_LST("se_ibm_lstValue"),
  VALUE_TAI("se_ibm_taiValue"),
  VALUE_PLOIDY("se_ibm_ploidyValue"),
  VALUE_PURITY("se_ibm_purityValue"),
  VALUE_RNA_QUALITY("se_ibm_rnaQualityValue"),
  VALUE_MS_SIGNATURE("se_ibm_ms_mutSigValue"),
  VALUE_MS_INTERVAL("se_ibm_ms_interval"),
  VALUE_MS_SNV_NUMBER("se_ibm_ms_snvNumber"),
  VALUE_MS_SAMPLES("se_ibm_ms_samples"),
  VALUE_MS_SEQUENCING("se_ibm_ms_sequencing"),
  VALUE_MSI_SENSOR("se_ibm_msiValue"),
  VALUE_TMB_SNV("se_ibm_tmb_snvValue"),
  VALUE_TMB_INDEL("se_ibm_tmb_indelValue"),
  VALUE_TMB("se_ibm_tmbValue"),
  VALUE_TOP_ART_MUT_SIG("se_ibm_mutSigValue"),
  VALUE_TOP_ART_MUT_SIG_POINTS("se_ibm_mutSigPoints"),
  VALUE_TOP_ART_SOM_ALT("se_ibm_somAltValue"),
  VALUE_TOP_ART_SOM_ALT_POINTS("se_ibm_somAltPoints"),
  VALUE_TOP_ART_HRD("se_ibm_hrdValue"),
  VALUE_TOP_ART_HRD_POINTS("se_ibm_hrdPoints"),
  VALUE_TOP_ART_GERM_LINE("se_ibm_germLineValue"),
  VALUE_TOP_ART_GERM_LINE_POINTS("se_ibm_germLinePoints"),
  VALUE_TOP_ART_TOTAL("se_ibm_topArtTotal"),
  VALUE_PI3K_AKT_MTOR("se_ibm_pi3kValue"),
  VALUE_TYROSINE_KINASE("se_ibm_tyrosineValue"),
  VALUE_RAF_MEK_ERK("se_ibm_rafMekErkValue"),
  VALUE_DNA_DAMAGE_RESPONSE("se_ibm_dnaValue"),
  VALUE_DEVELOPMENTAL_PATHWAYS("se_ibm_developmentalValue"),
  VALUE_IMMUNOTHERAPY("se_ibm_immunotherapyValue"),
  VALUE_CELL_CYCLE("se_ibm_cellCycleValue"),
  VALUE_OTHER("se_ibm_otherValue"),
  VALUE_ADDITIONAL_INFO("se_ibm_additionalInfoValue");

  private final String value;

  SeIbmEnum(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return this.value;
  }
}
