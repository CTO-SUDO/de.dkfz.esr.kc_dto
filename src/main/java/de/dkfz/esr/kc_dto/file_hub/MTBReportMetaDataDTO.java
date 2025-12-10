package de.dkfz.esr.kc_dto.file_hub;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 - 2025 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 * 
 * For more Details see LICENSE.txt
 * #L%
 */

import de.dkfz.esr.json_library.GsonClass;
import java.io.Serializable;
import java.util.List;

public class MTBReportMetaDataDTO  extends GsonClass implements Serializable {
	private String pid;

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	private MTBReportPatientDTO patient;
	private String question;
	private String tumorboard_date;
	private String physician;
	private String diagnosis;
	private String morphology;
	private String topology;
	private String analysis;
	private String applicant;
	private String reportcomment;
	private String othernotes;
	private String snv;
	private String indel;
	private String hrd;
	private String lst;
	private String tai;
	private String tmb;
	private String ploidy;
	private String purity;
	private String sample;
	private String participants;
	private List<MTBTherapyDTO> complex_therapies;
	private List<RecommendationDTO> suggestions;
	private List<TrialDTO> trials;
	private List<RecommendationDTO> reportPrognosticBiomarkers;
	private List<RecommendationDTO> reportDiagnosticBiomarkers;
	private List<GermlineDTO> germlines;
	private List<String> diagnostics;

	public MTBReportPatientDTO getPatient() {
		return patient;
	}

	public void setPatient(MTBReportPatientDTO patient) {
		this.patient = patient;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getTumorboard_date() {
		return tumorboard_date;
	}

	public void setTumorboard_date(String tumorboard_date) {
		this.tumorboard_date = tumorboard_date;
	}

	public String getPhysician() {
		return physician;
	}

	public void setPhysician(String physician) {
		this.physician = physician;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getMorphology() {
		return morphology;
	}

	public void setMorphology(String morphology) {
		this.morphology = morphology;
	}

	public String getTopology() {
		return topology;
	}

	public void setTopology(String topology) {
		this.topology = topology;
	}

	public String getAnalysis() {
		return analysis;
	}

	public void setAnalysis(String analysis) {
		this.analysis = analysis;
	}

	public String getApplicant() {
		return applicant;
	}

	public void setApplicant(String applicant) {
		this.applicant = applicant;
	}

	public String getReportcomment() {
		return reportcomment;
	}

	public void setReportcomment(String reportcomment) {
		this.reportcomment = reportcomment;
	}

	public String getOthernotes() {
		return othernotes;
	}

	public void setOthernotes(String othernotes) {
		this.othernotes = othernotes;
	}

	public String getSnv() {
		return snv;
	}

	public void setSnv(String snv) {
		this.snv = snv;
	}

	public String getIndel() {
		return indel;
	}

	public void setIndel(String indel) {
		this.indel = indel;
	}

	public String getHrd() {
		return hrd;
	}

	public void setHrd(String hrd) {
		this.hrd = hrd;
	}

	public String getLst() {
		return lst;
	}

	public void setLst(String lst) {
		this.lst = lst;
	}

	public String getTai() {
		return tai;
	}

	public void setTai(String tai) {
		this.tai = tai;
	}

	public String getTmb() {
		return tmb;
	}

	public void setTmb(String tmb) {
		this.tmb = tmb;
	}

	public String getPloidy() {
		return ploidy;
	}

	public void setPloidy(String ploidy) {
		this.ploidy = ploidy;
	}

	public String getPurity() {
		return purity;
	}

	public void setPurity(String purity) {
		this.purity = purity;
	}

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getParticipants() {
		return participants;
	}

	public void setParticipants(String participants) {
		this.participants = participants;
	}

	public List<MTBTherapyDTO> getComplex_therapies() {
		return complex_therapies;
	}

	public void setComplex_therapies(List<MTBTherapyDTO> complex_therapies) {
		this.complex_therapies = complex_therapies;
	}

	public List<RecommendationDTO> getSuggestions() {
		return suggestions;
	}

	public void setSuggestions(List<RecommendationDTO> suggestions) {
		this.suggestions = suggestions;
	}

	public List<TrialDTO> getTrials() {
		return trials;
	}

	public void setTrials(List<TrialDTO> trials) {
		this.trials = trials;
	}

	public List<RecommendationDTO> getReportPrognosticBiomarkers() {
		return reportPrognosticBiomarkers;
	}

	public void setReportPrognosticBiomarkers(List<RecommendationDTO> reportPrognosticBiomarkers) {
		this.reportPrognosticBiomarkers = reportPrognosticBiomarkers;
	}

	public List<RecommendationDTO> getReportDiagnosticBiomarkers() {
		return reportDiagnosticBiomarkers;
	}

	public void setReportDiagnosticBiomarkers(List<RecommendationDTO> reportDiagnosticBiomarkers) {
		this.reportDiagnosticBiomarkers = reportDiagnosticBiomarkers;
	}

	public List<GermlineDTO> getGermlines() {
		return germlines;
	}

	public void setGermlines(List<GermlineDTO> germlines) {
		this.germlines = germlines;
	}

	public List<String> getDiagnostics() {
		return diagnostics;
	}

	public void setDiagnostics(List<String> diagnostics) {
		this.diagnostics = diagnostics;
	}

	public MTBReportMetaDataDTO() {
	}

	public MTBReportMetaDataDTO(String pid, MTBReportPatientDTO patient, String question, String tumorboard_date,
			String physician, String diagnosis, String morphology, String topology, String analysis,
			String applicant, String reportcomment, String othernotes, String snv, String indel,
			String hrd,
			String lst, String tai, String tmb, String ploidy, String purity, String sample,
			String participants, List<MTBTherapyDTO> complex_therapies, List<RecommendationDTO> suggestions, List<TrialDTO> trials,
			List<RecommendationDTO> reportPrognosticBiomarkers, List<RecommendationDTO> reportDiagnosticBiomarkers,
			List<GermlineDTO> germlines,
			List<String> diagnostics) {
		this.pid = pid;
		this.patient = patient;
		this.question = question;
		this.tumorboard_date = tumorboard_date;
		this.physician = physician;
		this.diagnosis = diagnosis;
		this.morphology = morphology;
		this.topology = topology;
		this.analysis = analysis;
		this.applicant = applicant;
		this.reportcomment = reportcomment;
		this.othernotes = othernotes;
		this.snv = snv;
		this.indel = indel;
		this.hrd = hrd;
		this.lst = lst;
		this.tai = tai;
		this.tmb = tmb;
		this.ploidy = ploidy;
		this.purity = purity;
		this.sample = sample;
		this.participants = participants;
		this.complex_therapies = complex_therapies;
		this.suggestions = suggestions;
		this.trials = trials;
		this.reportPrognosticBiomarkers = reportPrognosticBiomarkers;
		this.reportDiagnosticBiomarkers = reportDiagnosticBiomarkers;
		this.germlines = germlines;
		this.diagnostics = diagnostics;
	}
}
