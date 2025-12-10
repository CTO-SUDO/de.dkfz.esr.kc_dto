package de.dkfz.esr.kc_dto.kc_pool;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.biomarker.Biomarker;
import de.dkfz.esr.kc_dto.enums.EvidenceStateEnum;
import de.dkfz.esr.kc_dto.enums.IBMEntryTypeEnum;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.jsoup.Jsoup;

public class BiomarkerData extends
		GsonClass implements Cloneable, Comparable<BiomarkerData> {

	private UUID id;
	private String pid;
	private List<IntegratedBiomarkerData> ibms;
	private List<GenomicData> variants;
	private Biomarker biomarker;
	private UUID external_id;
	private String biomarker_name;

	public UUID getExternal_id() {
		return external_id;
	}

	public BiomarkerData(UUID id, String pid,
			List<IntegratedBiomarkerData> ibms,
			List<GenomicData> variants, Biomarker biomarker,
			List<String> custom, Boolean used, String user, Boolean validated, String validation_user,
			LocalDateTime validation_date) {
		this.id = id;
		this.ibms = ibms;
		this.variants = variants;
		this.pid = pid;
		this.custom = custom;
		this.biomarker = biomarker;
		this.used = used;
		this.user = user;
		this.validated = validated;
		this.validation_user = validation_user;
		this.validation_date = validation_date;
	}

	public BiomarkerData(UUID id, String pid, IntegratedBiomarkerData ibm,
			GenomicData variant, Biomarker biomarker, String customBM, Boolean used, String user,
			Boolean validated,
			String validation_user, LocalDateTime validation_date) {
		this.id = id;
		this.pid = pid;
		this.ibms = new ArrayList<>();
		if (ibm != null) {
			ibms.add(ibm);
		}
		this.variants = new ArrayList<>();
		if (variant != null) {
			variants.add(variant);
		}
		this.custom = new ArrayList<>();
		if (customBM != null) {
			custom.add(customBM);
		}
		this.biomarker = biomarker;
		this.used = used;
		this.user = user;
		this.validated = validated;
		this.validation_user = validation_user;
		this.validation_date = validation_date;
	}

	public Biomarker getBiomarker() {
		return biomarker;
	}

	public void setBiomarker(Biomarker biomarker) {
		this.biomarker = biomarker;
	}

	private List<String> custom;
	private Boolean used;
	private String user;

	private Boolean validated;
	private String validation_user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime validation_date;

	public void setExternal_id(UUID external_id) {
		this.external_id = external_id;
	}

	public String getBiomarker_name() {
		return biomarker_name;
	}

	public void setBiomarker_name(String biomarker_name) {
		this.biomarker_name = biomarker_name;
	}

	public BiomarkerData() {
	}

	public String getType() {
		boolean ibmsEmpty = ibms == null || ibms.isEmpty();
		boolean mbmEmpty = variants == null || variants.isEmpty();
		boolean customEmpty = custom == null || custom.isEmpty();
		boolean biomarker = this.biomarker == null;
		if (!ibmsEmpty && biomarker && mbmEmpty && customEmpty && ibms.size() == 1) {
			return "IBM";
		} else if (ibmsEmpty && biomarker && !mbmEmpty && customEmpty && variants.size() == 1) {
			return "MBM";
		} else if (ibmsEmpty && biomarker && mbmEmpty && !customEmpty && custom.size() == 1) {
			return "Custom";
		} else if (!biomarker) {
			return "CBM";
		} else {
			return "Combined";
		}
	}

	public Boolean getValidated() {
		return validated;
	}

	public void setValidated(Boolean validated) {
		this.validated = validated;
	}

	public String getValidatedString() {
		if (validated == null) {
			return "0";
		} else if (validated) {
			return "1";
		} else {
			return "2";
		}
	}

	public void setValidatedString(String validatedString) {
		switch (validatedString) {
			case "0":
				this.validated = null;
				break;
			case "1":
				this.validated = true;
				break;
			case "2":
				this.validated = false;
				break;
		}
	}

	public String getValidation_user() {
		return validation_user;
	}

	public void setValidation_user(String validation_user) {
		this.validation_user = validation_user;
	}

	public LocalDateTime getValidation_date() {
		return validation_date;
	}

	public void setValidation_date(LocalDateTime validation_date) {
		this.validation_date = validation_date;
	}

	public List<EvidenceBase> getEvidenceBases() {
		List<EvidenceBase> findings = new ArrayList<>();
		findings.add(new EvidenceBase(EvidenceStateEnum.POSITIVE, getFindingText(), "",
				new ArrayList<>(), 0));
		return findings;
	}

	public boolean isNewName() {
		return getBiomarker_name() != null && !getBiomarker_name().isEmpty();
	}

	public boolean isNameEqual(String name) {
		return getFindingText().equals(name);
	}

	public String getFindingText() {
		if (getBiomarker_name() == null || getBiomarker_name().isEmpty()) {
			String text = null;
			for (GenomicData gd : getVariants()) {
				String evidence_text;
				switch (gd.getType().toLowerCase()) {
					case "snv":
					case "indel":
					case "indel_germline":
					case "indel germline":
					case "gsmvs":
					case "snv_germline":
					case "snv germline":
						evidence_text =
								"<b>" + gd.getGene() + "</b><i>" +
										(gd.getCanonical_transcript() != null
												&& gd.getCanonical_transcript().getTranscript() != null
												&& !gd.getCanonical_transcript().getTranscript().isEmpty() ? ", "
												+ gd.getCanonical_transcript().getTranscript()
												+ (gd.getCanonical_transcript().getTranscript_version() != null ? "."
												+ gd.getCanonical_transcript().getTranscript_version() : "")
												+ (gd.getCanonical_transcript().getExon() != null ? ":exon"
												+ gd.getCanonical_transcript().getExon() : "")
												+ (gd.getCanonical_transcript().getVariant_on_gene() != null ? ", c."
												+ gd.getCanonical_transcript().getVariant_on_gene() : "")
												+ (gd.getCanonical_transcript().getVariant_on_protein() != null ? ", p."
												+ gd.getCanonical_transcript().getVariant_on_protein() : "")
												: "")
										+ (gd.getTumor_dna_af() != null ? ", DNA-AF=" + gd.getTumor_dna_af() : "")
										+ (gd.getTumor_rna_af() != null ? ", RNA-AF=" + gd.getTumor_rna_af() : "")
										+ (gd.getControl_control_af() != null ? ", Control-DNA-AF="
										+ gd.getControl_control_af() : "") + "</i>";
						break;
					case "fusion":
						evidence_text =
								"<b>" + gd.getGene() + "</b><i>" + " - " + gd.getGene_fusion().toString()
										+ " - Fusion</i>";
						break;
					case "cnv":
						evidence_text =
								"<b>" + gd.getGene() + "</b><i>" + ": "
										+ (gd.getCnv_typesAsString() != null ? gd.getCnv_typesAsString()
										.replace("DUP, AMP", "Amplifikation")
										.replace("DEL", "Unvollständiger Kopienzahlverlust")
										.replace("homoDel", "Vollständiger Kopienzahlverlust")
										.replace("DUP", "Zugewinn")
										.replace(", ", " und ") : "")
										+ (gd.getTcn() != null && gd.getCnv_typesAsString() != null
										&& !gd.getCnv_typesAsString().contains("TCNneutral") ? " (TCN " + gd.getTcn()
										+ "/"
										+ gd.getPloidy() + "P)" : "") + "</i>";
						break;
					case "rna":
						String rna_text = "";
						if(gd.getExpression() != null && gd.getExpression().floatValue() == 0 ){
							rna_text = "Nicht exprimiert";
						}else if (gd.getZ_score() != null){
							if(gd.getZ_score().floatValue() > 2.0){
								rna_text = "Sehr hohe Expression";
							}
							else if(gd.getZ_score().floatValue() <= 2.0 && gd.getZ_score().floatValue() > 1.0) {
								rna_text = "Hohe Expression";
							}
							else if(gd.getZ_score().floatValue() >= -2.0 && gd.getZ_score().floatValue() <0 -1.0) {
								rna_text = "Niedrige Expression";
							}
							else if(gd.getZ_score().floatValue() < -2.0) {
								rna_text = "Sehr niedrige Expression";
							}
							else rna_text = "Normale Expression";
						}
								evidence_text =
								"<b>" + gd.getGene() + "</b> "+ rna_text +
										(gd.getZ_score() != null ? " <i>" + ": Z-Score " + gd.getZ_score() + " </i>" :"");
						break;
					default:
						evidence_text = "<b>" + gd.getGene() + "</b>";
						break;
				}
				text = (text != null ? text + ", " + evidence_text : evidence_text);
			}
			for (IntegratedBiomarkerData ibm : getIbms()) {
				String evidence_text = "";
				switch (ibm.getType()) {
					case TMB:
						String last = "";
						if (ibm.getEntryByType(IBMEntryTypeEnum.TMB) != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() > 10) {
							last = "Sehr hohe ";
						} else if (ibm.getEntryByType(IBMEntryTypeEnum.TMB) != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() > 5) {
							last = "Hohe ";
						}
						evidence_text =
								last + "Mutationslast: <i>" + (ibm.getEntryByType(IBMEntryTypeEnum.SNVS) != null
										&& ibm.getEntryByType(IBMEntryTypeEnum.SNVS).getIntegerValue() != null ?
										ibm.getEntryByType(IBMEntryTypeEnum.SNVS).getIntegerValue() + " SNVs " : "") + (
										ibm.getEntryByType(IBMEntryTypeEnum.INDELS) != null
												&& ibm.getEntryByType(IBMEntryTypeEnum.INDELS).getIntegerValue() != null ?
												ibm.getEntryByType(IBMEntryTypeEnum.INDELS).getIntegerValue() + " Indels "
												: "")
										+ (ibm.getEntryByType(IBMEntryTypeEnum.TMB) != null
										&& ibm.getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() != null ?
										" entspr. "
												+ ibm.getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() + " mut/MB "
										: "")
										+ "</i>";
						break;
					case HRD_LST_TAI:
						String score = "";
						if (ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE) != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() > 20) {
							score = "Deutlich erhöhte ";
						} else if (ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE) != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() != null
								&& ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() > 10) {
							score = "Erhöhte ";
						}
						evidence_text =
								score + "HRD-Scores: <i>" + (ibm.getEntryByType(IBMEntryTypeEnum.HRD) != null
										&& ibm.getEntryByType(IBMEntryTypeEnum.HRD).getIntegerValue() != null ? " HRD "
										+ ibm.getEntryByType(IBMEntryTypeEnum.HRD).getIntegerValue() : "") + (
										ibm.getEntryByType(IBMEntryTypeEnum.LST) != null && ibm.getEntryByType(
												IBMEntryTypeEnum.LST).getIntegerValue() != null ? " LST "
												+ ibm.getEntryByType(
												IBMEntryTypeEnum.LST).getIntegerValue() : "") + (
										ibm.getEntryByType(IBMEntryTypeEnum.TAI) != null && ibm.getEntryByType(
												IBMEntryTypeEnum.TAI).getIntegerValue() != null ? " TAI "
												+ ibm.getEntryByType(
												IBMEntryTypeEnum.TAI).getIntegerValue() : "") + "</i>";
						break;
					case TOPART:
						int topart_score = -1;
						if (ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() != null
								|| ibm.getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue() != null
								|| ibm.getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue() != null
								|| ibm.getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue() != null) {
							topart_score =
									(ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() != null
											? ibm.getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() : 0) +
											(ibm.getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue() != null
													? ibm.getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue()
													: 0)
											+
											(ibm.getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue() != null
													? ibm.getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue()
													: 0)
											+
											(ibm.getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue() != null
													? ibm.getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue()
													: 0);
						}
						if (topart_score != -1) {
							evidence_text = "TOP-ART Score <i>" + topart_score
									+ " (Biomarker-positiv). Evaluation eines Studieneinschlusses in TOPART möglich</i>";
						}
						break;
					default:
						evidence_text = ibm.getName();
						break;
				}
				text = (text != null ? text + ", " + evidence_text : evidence_text);
			}
			for (String custom : getCustom()) {
				text = (text != null ? text + ", " + custom : custom);
			}
			if (getBiomarker() != null) {
				text = (text != null ? text + ", " + getBiomarker().getBiomarker()
						: getBiomarker().getBiomarker());
			}
			return text;
		}else {
			return getBiomarker_name();
		}
	}

	public String getFindingTextUnformatted() {
		return Jsoup.parse(getFindingText()).text();
	}

	public String getNameLong() {
		StringBuilder name = new StringBuilder();
		if (variants != null) {
			for (int i = 0; i < variants.size(); i++) {
				if (i == 0) {
					name.append(variants.get(i).getGene()).append(" (")
							.append(variants.get(i).getType()).append(")");
				} else {
					name.append("/ ").append(variants.get(i).getGene()).append(" (")
							.append(variants.get(i).getType()).append(")");
				}
			}
		}
		if (ibms != null) {
			for (int i = 0; i < ibms.size(); i++) {
				if (i == 0 && (name.length() == 0)) {
					name.append(ibms.get(i).getName());
				} else {
					name.append("/ ").append(ibms.get(i).getName());
				}
			}
		}
		if (custom != null) {
			for (int i = 0; i < custom.size(); i++) {
				if (i == 0 && (name.length() == 0)) {
					name.append(custom.get(i));
				} else {
					name.append("/ ").append(custom.get(i));
				}
			}
		}
		if (getBiomarker() != null) {
			if (name.length() == 0) {
				name.append(getBiomarker().getBiomarker());
			} else {
				name.append("/ ").append(getBiomarker().getBiomarker());
			}
		}
		return name.toString();
	}

	public String getName() {
		StringBuilder name = new StringBuilder();
		if (variants != null) {
			for (int i = 0; i < variants.size(); i++) {
				if (i == 0) {
					name.append(variants.get(i).getGene());
				} else {
					name.append("/ ").append(variants.get(i).getGene());
				}
			}
		}
		if (ibms != null) {
			for (int i = 0; i < ibms.size(); i++) {
				if (i == 0 && (name.length() == 0)) {
					name.append(ibms.get(i).getName());
				} else {
					name.append("/ ").append(ibms.get(i).getName());
				}
			}
		}
		if (custom != null) {
			for (int i = 0; i < custom.size(); i++) {
				if (i == 0 && (name.length() == 0)) {
					name.append(custom.get(i));
				} else {
					name.append("/ ").append(custom.get(i));
				}
			}
		}
		if (getBiomarker() != null) {
			if (name.length() == 0) {
				name.append(getBiomarker().getBiomarker());
			} else {
				name.append("/ ").append(getBiomarker().getBiomarker());
			}
		}
		return name.toString();
	}

	public String getFormattedDate() {
		return this.validation_date != null ? this.validation_date.format(
				DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")) : null;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public List<String> getCustom() {
		return custom;
	}

	public void setCustom(List<String> custom) {
		this.custom = custom;
	}

	public Boolean getUsed() {
		return used != null ? used : false;
	}

	public void setUsed(Boolean used) {
		this.used = used;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public List<IntegratedBiomarkerData> getIbms() {
		return ibms;
	}

	public void setIbms(List<IntegratedBiomarkerData> ibms) {
		this.ibms = ibms;
	}

	public List<GenomicData> getVariants() {
		return variants;
	}

	public void setVariants(List<GenomicData> variants) {
		this.variants = variants;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(id, pid, ibms != null ? ibms : new ArrayList<>(),
						variants != null ? variants : new ArrayList<>(),
						custom != null ? custom : new ArrayList<>()
				);
	}

	@Override
	public boolean equals(Object o) {
		return getId().equals(((BiomarkerData) o).getId());
	}

	@Override
	public int compareTo(BiomarkerData other) {
		return this.getName().compareTo(other.getName());
	}

	@Override
	protected BiomarkerData clone() throws CloneNotSupportedException {
		BiomarkerData clone = (BiomarkerData) super.clone();

		ArrayList<IntegratedBiomarkerData> ibms = new ArrayList<>();
		for (IntegratedBiomarkerData ibm : getIbms()) {
			ibms.add((IntegratedBiomarkerData) ibm.clone());
		}
		clone.setIbms(ibms);

		ArrayList<GenomicData> variants = new ArrayList<>();
		for (GenomicData variant : getVariants()) {
			variants.add((GenomicData) variant.clone());
		}
		clone.setVariants(variants);

		ArrayList<String> customs = new ArrayList<>(getCustom());
		clone.setCustom(customs);

		return clone;
	}

}
