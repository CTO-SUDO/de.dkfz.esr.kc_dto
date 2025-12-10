package de.dkfz.esr.kc_dto.selenium;



public enum SeIbmEditDialogEnum implements SeleniumEnum {

  /*
   * Ploidy Tab
   */

  PLOIDY_COMMENT("se_ibm_biomarkerEdit_ploidyComment"),
  PLOIDY_DROPDOWN("se_ibm_biomarkerEdit_ploidyDropdown"),
  PLOIDY_DROPDOWN_ID("se_ibm_biomarkerEdit_ploidyDropdownId"),
  PLOIDY_NA("se_ibm_biomarkerEdit_ploidyNa"),
  PLOIDY_TAB("se_ibm_biomarkerEdit_ploidyTab"),
  PLOIDY_VALUE("se_ibm_biomarkerEdit_ploidyValue"),
  PLOIDY_WARNING_TEXT("se_ibm_biomarkerEdit_ploidyWarning"),


  /*
   * TMB Tab
   */

  TMB_COMMENT("se_ibm_biomarkerEdit_tmbComment"),
  TMB_TAB("se_ibm_biomarkerEdit_tmbTab"),
  TMB_SNV_NA("se_ibm_biomarkerEdit_tmbSnvNa"),
  TMB_SNV_VALUE("se_ibm_biomarkerEdit_tmbSnvValue"),
  TMB_INDEL_NA("se_ibm_biomarkerEdit_tmbInDelNa"),
  TMB_INDEL_VALUE("se_ibm_biomarkerEdit_tmbInDelValue"),
  TMB_NA("se_ibm_biomarkerEdit_tmbNa"),
  TMB_VALUE("se_ibm_biomarkerEdit_tmbValue"),
  TMB_HIGH_NA("se_ibm_biomarkerEdit_tmbHighNa"),
  TMB_HIGH_VALUE("se_ibm_biomarkerEdit_tmbHighValue"),


  /*
   * HRD Tab
   */

  HRD_COMMENT("se_ibm_biomarkerEdit_hrdComment"),
  HRD_TAB("se_ibm_biomarkerEdit_hrdTab"),
  HRD_NA("se_ibm_biomarkerEdit_hrdNa"),
  HRD_VALUE("se_ibm_biomarkerEdit_hrdValue"),
  HRD_DROPDOWN("se_ibm_biomarkerEdit_hrdDropdown"),
  HRD_DROPDOWN_ID("se_ibm_biomarkerEdit_hrdDropdownId"),
  HRD_WARNING_TEXT("se_ibm_biomarkerEdit_hrdWarning"),
  LST_NA("se_ibm_biomarkerEdit_lstNa"),
  LST_VALUE("se_ibm_biomarkerEdit_lstValue"),
  LST_DROPDOWN("se_ibm_biomarkerEdit_lstDropdown"),
  LST_DROPDOWN_ID("se_ibm_biomarkerEdit_lstDropdownId"),
  LST_WARNING_TEXT("se_ibm_biomarkerEdit_lstWarning"),
  TAI_NA("se_ibm_biomarkerEdit_taiNa"),
  TAI_VALUE("se_ibm_biomarkerEdit_taiValue"),
  TAI_DROPDOWN("se_ibm_biomarkerEdit_taiDropdown"),
  TAI_DROPDOWN_ID("se_ibm_biomarkerEdit_taiDropdownId"),
  TAI_WARNING_TEXT("se_ibm_biomarkerEdit_taiWarning"),;

  private final String value;

  SeIbmEditDialogEnum(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return this.value;
  }
}
