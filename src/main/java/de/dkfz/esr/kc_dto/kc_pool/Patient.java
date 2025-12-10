package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.biomarker.ClinicalParameter;
import de.dkfz.esr.kc_dto.biomarker.Diagnosis;
import de.dkfz.esr.kc_dto.biomarker.Morphology;
import de.dkfz.esr.kc_dto.tumorboard.Tumorboard;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Patient extends GsonClass {

	private String pid;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime birth_date;
	private String gender;
	private String applicant;
	private String site;
	private String state;
	private Boolean patient_finished;
	private Boolean mtb_finished;
	private List<Tumorboard> tumorboards;
	private List<Sample> samples;
	private List<Diagnosis> diagnosis;
	private List<Morphology> morphologies;
	private List<Lesion> lesions;
	private List<Therapy> therapies;
	private List<ClinicalParameter> clinical_parameter;

	public Patient(String pid, LocalDateTime birth_date, String gender, String applicant, String site,
			String state, Boolean patient_finished, Boolean mtb_finished, List<Tumorboard> tumorboards,
			List<Sample> samples, List<Diagnosis> diagnosis, List<Morphology> morphologies,
			List<Lesion> lesions, List<Therapy> therapies, List<ClinicalParameter> clinical_parameter) {
		this.pid = pid;
		this.birth_date = birth_date;
		this.gender = gender;
		this.applicant = applicant;
		this.site = site;
		this.state = state;
		this.patient_finished = patient_finished;
		this.mtb_finished = mtb_finished;
		this.tumorboards = tumorboards;
		this.samples = samples;
		this.diagnosis = diagnosis;
		this.morphologies = morphologies;
		this.lesions = lesions;
		this.therapies = therapies;
		this.clinical_parameter = clinical_parameter;
	}

	public Patient() {
	}

	public Tumorboard getLastTumorboard() {
		if (tumorboards != null && tumorboards.size() > 0) {
			return getTumorboards().get(0);
		} else {
			return null;
		}
	}

	public LocalDate getLastTumorboardDate() {
		if (tumorboards != null && tumorboards.size() > 0) {
			return getTumorboards().get(0).getDate();
		} else {
			return null;
		}
	}

	public List<ClinicalParameter> getClinical_parameter() {
		if (clinical_parameter != null) {
			clinical_parameter.sort(null);
		} else {
			clinical_parameter = new ArrayList<>();
		}
		return clinical_parameter;
	}

	public void setClinical_parameter(
			List<ClinicalParameter> clinical_parameter) {
		this.clinical_parameter = clinical_parameter;
	}

	public List<ClinicalParameter> getClinical_parameterBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getClinical_parameter();
		} else {
			return getClinical_parameter().stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
	}

	public List<ClinicalParameter> getClinical_parameterBySamplesAndTypes(List<String> samples,
			List<String> types) {
		List<ClinicalParameter> clinicalParameters = getClinical_parameter();
		if (samples != null && !samples.isEmpty()) {
			clinicalParameters = clinicalParameters.stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
		if (types != null && !types.isEmpty()) {
			clinicalParameters = clinicalParameters.stream().filter(
							a -> a.isTypeMatching(types))
					.collect(Collectors.toList());
		}
		return clinicalParameters;
	}

	public List<ClinicalParameter> getNewestClinical_parameterBySamplesAndTypes(List<String> samples,
			List<String> types) {
		List<ClinicalParameter> clinicalParameters = getClinical_parameterBySamplesAndTypes(samples,
				types);
		List<ClinicalParameter> newestClinicalParameters = new ArrayList<>();
		for (String type : types) {
			clinicalParameters.stream().filter(a -> a.getType().equals(type)).sorted().findFirst()
					.ifPresent(newestClinicalParameters::add);

		}
		return newestClinicalParameters;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public LocalDateTime getBirth_date() {
		return birth_date;
	}

	public void setBirth_date(LocalDateTime birth_date) {
		this.birth_date = birth_date;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getApplicant() {
		return applicant;
	}

	public void setApplicant(String applicant) {
		this.applicant = applicant;
	}

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Boolean getPatient_finished() {
		return patient_finished;
	}

	public void setPatient_finished(Boolean patient_finished) {
		this.patient_finished = patient_finished;
	}

	public Boolean getMtb_finished() {
		return mtb_finished;
	}

	public void setMtb_finished(Boolean mtb_finished) {
		this.mtb_finished = mtb_finished;
	}

	public List<Tumorboard> getTumorboards() {
		if (tumorboards != null) {
			tumorboards.sort(null);
		} else {
			tumorboards = new ArrayList<>();
		}
		return tumorboards;
	}

	public void setTumorboards(List<Tumorboard> tumorboards) {
		this.tumorboards = tumorboards;
	}

	public List<Sample> getSamples() {
		if (samples != null) {
			samples.sort(null);
		} else {
			samples = new ArrayList<>();
		}
		return samples;
	}

	public void setSamples(List<Sample> samples) {
		this.samples = samples;
	}

	public List<String> getShortSamples() {
		if (samples != null) {
			samples.sort(null);
		} else {
			samples = new ArrayList<>();
		}
		return samples.stream().map(Sample::getSample).collect(Collectors.toList());
	}

	public List<Sample> getSamplesBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getSamples();
		} else {
			return getSamples().stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
	}

	public List<Therapy> getTherapies() {
		if (therapies != null) {
			therapies.sort(null);
		} else {
			therapies = new ArrayList<>();
		}
		return therapies;
	}

	public void setTherapies(List<Therapy> therapies) {
		this.therapies = therapies;
	}

	public List<Therapy> getTherapiesBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getTherapies();
		} else {
			return getTherapies().stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
	}

	public List<Lesion> getLesions() {
		if (lesions != null) {
			lesions.sort(null);
		} else {
			lesions = new ArrayList<>();
		}
		return lesions;
	}

	public void setLesions(List<Lesion> lesions) {
		this.lesions = lesions;
	}

	public List<Lesion> getLesionsBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getLesions();
		} else {
			return getLesions().stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
	}

	public List<Morphology> getMorphologies() {
		if (morphologies != null) {
			morphologies.sort(null);
		} else {
			morphologies = new ArrayList<>();
		}
		return morphologies;
	}

	public List<Morphology> getDistinctMorphologies() {
			List<Morphology> distinctMorphologies = new ArrayList<>();
		if(morphologies != null){
		for(Morphology m : morphologies){
			Morphology newM = new Morphology(null,m.getPid(),m.getSample(),m.getMorphology_value(),m.getMorphology_type(),m.getTumor_content(),m.getGrading(),m.getDocumentation_date(),null);
			if(!distinctMorphologies.contains(newM)){
				distinctMorphologies.add(newM);
			}
		}
			distinctMorphologies.sort(null);
		}
		return distinctMorphologies;
	}

	public List<Morphology> getDistinctMorphologiesBySamplesAndTypes(List<String> samples,
			List<String> types) {

		List<Morphology> distinctMorphologies = new ArrayList<>();
		if(morphologies != null) {
			distinctMorphologies = getDistinctMorphologies();
			if (samples != null && !samples.isEmpty()) {
				distinctMorphologies = distinctMorphologies.stream().filter(
								a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample()
										.isEmpty())
						.collect(Collectors.toList());
			}
			if (types != null && !types.isEmpty()) {
				distinctMorphologies = distinctMorphologies.stream().filter(
								a -> a.isTypeMatching(types))
						.collect(Collectors.toList());
			}
		}
		return distinctMorphologies;
	}

	public List<Morphology> getDistinctMorphologiesBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getDistinctMorphologies();
		} else {
			List<Morphology> distinctMorphologies = new ArrayList<>();
			if(morphologies != null) {
				for (Morphology m : morphologies.stream().filter(
								a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample()
										.isEmpty())
						.collect(Collectors.toList())) {
					Morphology newM = new Morphology(null, m.getPid(), m.getSample(), m.getMorphology_value(),
							m.getMorphology_type(), m.getTumor_content(), m.getGrading(),
							m.getDocumentation_date(), null);
					if (!distinctMorphologies.contains(newM)) {
						distinctMorphologies.add(newM);
					}
				}
				distinctMorphologies.sort(null);
			}
			return distinctMorphologies;
		}
	}

	public void setMorphologies(List<Morphology> morphologies) {
		this.morphologies = morphologies;
	}

	public List<Morphology> getMorphologiesBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getMorphologies();
		} else {
			return getMorphologies().stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
	}

	public List<Morphology> getMorphologiesBySamplesAndTypes(List<String> samples,
			List<String> types) {
		List<Morphology> morphologies = getMorphologies();
		if (samples != null && !samples.isEmpty()) {
			morphologies = morphologies.stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
		if (types != null && !types.isEmpty()) {
			morphologies = morphologies.stream().filter(
							a -> a.isTypeMatching(types))
					.collect(Collectors.toList());
		}
		return morphologies;
	}

	public List<Diagnosis> getDiagnosis() {
		if (diagnosis != null) {
			diagnosis.sort(null);
		} else {
			diagnosis = new ArrayList<>();
		}
		return diagnosis;
	}

	public void setDiagnosis(List<Diagnosis> diagnosis) {
		this.diagnosis = diagnosis;
	}

	public List<Diagnosis> getDiagnosisBySamples(List<String> samples) {
		if (samples == null || samples.isEmpty()) {
			return getDiagnosis();
		} else {
			return getDiagnosis().stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
	}

	public List<Diagnosis> getDiagnosisBySamplesAndTypes(List<String> samples, List<String> types) {
		List<Diagnosis> diagnosis = getDiagnosis();
		if (samples != null && !samples.isEmpty()) {
			diagnosis = diagnosis.stream().filter(
							a -> samples.contains(a.getSample()) || a.getSample() == null || a.getSample().isEmpty())
					.collect(Collectors.toList());
		}
		if (types != null && !types.isEmpty()) {
			diagnosis = diagnosis.stream().filter(
							a -> a.isTypeMatching(types))
					.collect(Collectors.toList());
		}
		return diagnosis;
	}

	public String getPresentationStatus() {
		if (this.getPatient_finished() == null) {
			this.setPatient_finished(false);
			return "Ongoing";
		} else {
			return this.getPatient_finished() ? "Finished" : "Ongoing";
		}
	}
}
