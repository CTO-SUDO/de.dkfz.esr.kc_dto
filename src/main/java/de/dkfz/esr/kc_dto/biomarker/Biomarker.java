package de.dkfz.esr.kc_dto.biomarker;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 - 2023 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.GsonHelper;
import de.dkfz.esr.json_library.datetransformer.JsonObjectDeserializer;
import de.dkfz.esr.json_library.datetransformer.JsonObjectSerializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.BiomarkerDataTypeEnum;
import de.dkfz.esr.kc_dto.enums.BiomarkerMessageTypeEnum;
import de.dkfz.esr.kc_dto.enums.BiomarkerStateEnum;
import de.dkfz.esr.kc_dto.kc_pool.Recommendation;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Biomarker extends GsonClass implements Serializable, Comparable<Biomarker>, Cloneable {

	private UUID biomarker_id;
	private Integer biomarker_version;
	private String pid;
	private String sample;
	private BiomarkerDataTypeEnum type;
	private String sub_type;
	private String biomarker_group;
	private String biomarker;
	private Boolean validated;
	private String validation_user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime validation_date;

	public boolean isTypeMatching(List<String> types) {
		return types.contains(getSub_type());
	}

	public boolean isGroupMatching(List<String> groups) {
		return groups.contains(getBiomarker_group());
	}

	public boolean isValidationError(){
		if (entry_date != null && validation_date != null) {
			Duration duration = Duration.between(validation_date, entry_date);
			if (entry_date.isAfter(validation_date)) {
				return duration.getSeconds() > 1;
			}
		}
		return false;
	}

	public Biomarker(UUID biomarker_id, Integer biomarker_version, String pid, String sample,
			BiomarkerDataTypeEnum type, String sub_type, String biomarker_group, String biomarker,
			Boolean validated,
			String validation_user, LocalDateTime validation_date, BiomarkerMessageTypeEnum message_type,
			String message_text,
			Boolean selected, BiomarkerStateEnum state, String comment, String entry_user,
			LocalDateTime entry_date,
			UUID biomarker_data_id,
			Integer biomarker_data_version) {
		this.biomarker_id = biomarker_id;
		this.biomarker_version = biomarker_version;
		this.pid = pid;
		this.sample = sample;
		this.type = type;
		this.sub_type = sub_type;
		this.biomarker_group = biomarker_group;
		this.validated = validated;
		this.validation_user = validation_user;
		this.validation_date = validation_date;
		this.message_type = message_type;
		this.message_text = message_text;
		this.selected = selected;
		this.state = state;
		this.comment = comment;
		this.entry_user = entry_user;
		this.entry_date = entry_date;
		this.biomarker_data_id = biomarker_data_id;
		this.biomarker_data_version = biomarker_data_version;
		this.biomarker = biomarker;
	}

	public Biomarker(UUID biomarker_id, Integer biomarker_version, String pid, String sample,
			BiomarkerDataTypeEnum type, String sub_type, String biomarker_group, String biomarker,
			Boolean validated,
			String validation_user, LocalDateTime validation_date, BiomarkerMessageTypeEnum message_type,
			String message_text,
			Boolean selected, BiomarkerStateEnum state, String comment, String entry_user,
			LocalDateTime entry_date,
			UUID biomarker_data_id,
			Integer biomarker_data_version,
			JsonObject biomarker_data, List<Biomarker> biomarker_history,
			List<BiomarkerDiscussion> discussion) {
		this.biomarker_id = biomarker_id;
		this.biomarker_version = biomarker_version;
		this.pid = pid;
		this.sample = sample;
		this.type = type;
		this.sub_type = sub_type;
		this.biomarker_group = biomarker_group;
		this.validated = validated;
		this.validation_user = validation_user;
		this.validation_date = validation_date;
		this.message_type = message_type;
		this.message_text = message_text;
		this.selected = selected;
		this.state = state;
		this.comment = comment;
		this.entry_user = entry_user;
		this.entry_date = entry_date;
		this.biomarker_data_id = biomarker_data_id;
		this.biomarker_data_version = biomarker_data_version;
		this.biomarker_data = biomarker_data;
		this.biomarker_history = biomarker_history;
		this.discussion = discussion;
		this.biomarker = biomarker;
	}

	private BiomarkerMessageTypeEnum message_type;
	private String message_text;
	private Boolean selected;
	private BiomarkerStateEnum state;
	private String comment;
	private List<BiomarkerDiscussion> discussion;
	private List<Recommendation> recommendations;

	private transient boolean showDetails = false;
	private transient boolean edit = false;

	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}

	public boolean isShowDetails() {
		return showDetails;
	}

	public void setShowDetails(boolean showDetails) {
		this.showDetails = showDetails;
	}

	public List<Recommendation> getRecommendations() {
		return recommendations;
	}

	public void setRecommendations(List<Recommendation> recommendations) {
		this.recommendations = recommendations;
	}

	public LocalDateTime getValidation_date() {
		return validation_date;
	}

	private String entry_user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;
	private UUID biomarker_data_id;
	private Integer biomarker_data_version;
	@JsonSerialize(using = JsonObjectSerializer.class)
	@JsonDeserialize(using = JsonObjectDeserializer.class)
	private JsonObject biomarker_data;
	private List<Biomarker> biomarker_history;

	public void setValidation_date(LocalDateTime validation_date) {
		this.validation_date = validation_date;
	}

	public Biomarker() {
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public IBiomarkerType getBiomarkerByGroupAndSubType(String group, String sub_type) {
		switch (group) {
			case "Morphology":
				return getMorphology();
			case "Diagnosis":
				return getDiagnosis();
			case "Clinical Parameter":
				return getClinicalParameter();
			case "Other":
				return getOtherBiomarker();
			case "HLA Typing":
				switch (sub_type) {
					case "HLA Typing":
						return getHLATyping();
					case "HLA Typings":
						return getHLATypings();
					default:
						return null;
				}
			case "Pharmacogenomic":
				return getPharmacogenomic();
			case "Biomarker Profiles":
				switch (sub_type) {
					case "TopArt":
						return getTopArt();
					default:
						return null;
				}
			default:
				return null;
		}
	}

	public TopArt getTopArt() {
		if (biomarker_data != null && getBiomarker_group().equals("Biomarker Profiles")
				&& getSub_type().equals("TopArt")) {
			Type type = new TypeToken<TopArt>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public void setTopArt(TopArt topart) {
		setBiomarker(topart.getName());
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(topart.toJSON(), type));
	}

	public Diagnosis getDiagnosis() {
		if (biomarker_data != null && getBiomarker_group().equals("Diagnosis")) {
			Type type = new TypeToken<Diagnosis>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public void setDiagnosis(Diagnosis diagnosis) {
		setBiomarker(diagnosis.getDiagnosis_type() + ": " + diagnosis.getDiagnosis_value());
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(diagnosis.toJSON(), type));
	}

	public Morphology getMorphology() {
		if (biomarker_data != null && getBiomarker_group().equals("Morphology")) {
			Type type = new TypeToken<Morphology>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public void setMorphology(Morphology morphology) {
		setBiomarker(morphology.getMorphology_type() + ": " + morphology.getMorphology_value());
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(morphology.toJSON(), type));
	}

	public ClinicalParameter getClinicalParameter() {
		if (biomarker_data != null && getBiomarker_group().equals("Clinical Parameter")) {
			Type type = new TypeToken<ClinicalParameter>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public OtherBiomarker getOtherBiomarker() {
		if (biomarker_data != null && getBiomarker_group().equals("Other")) {
			Type type = new TypeToken<OtherBiomarker>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public void setOtherBiomarker(OtherBiomarker otherBiomarker) {
		setBiomarker(otherBiomarker.getText());
		setSub_type(otherBiomarker.getText());
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(otherBiomarker.toJSON(), type));
	}

	public void setClinicalParameter(ClinicalParameter clinicalParameter) {
		setBiomarker(clinicalParameter.getValue());
		setSub_type(clinicalParameter.getType());
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(clinicalParameter.toJSON(), type));
	}

	public HLATyping getHLATypings() {
		if (biomarker_data != null && getSub_type().equals("HLA Typings")) {
			Type type = new TypeToken<HLATyping>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public HLATypingSample getHLATyping() {
		if (biomarker_data != null && getSub_type().equals("HLA Typing")) {
			Type type = new TypeToken<HLATypingSample>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public PharmacogenomicResult getPharmacogenomic() {
		if (biomarker_data != null && getSub_type().equals("Pharmacogenomic")) {
			Type type = new TypeToken<PharmacogenomicResult>() {
			}.getType();
			return GsonHelper.get().getNewGson().fromJson(biomarker_data, type);
		} else {
			return null;
		}
	}

	public void setPharmacogenomic(PharmacogenomicResult pharmacogenomic) {
		setBiomarker(pharmacogenomic.getGene() + " (" + pharmacogenomic.getHarmonized_genotype() + ";"
				+ pharmacogenomic.getHarmonized_phenotype() + ")");
		setSub_type("Pharmacogenomic");
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(pharmacogenomic.toJSON(), type));
	}


	public String getValidatedString() {
		if (this.validated == null) {
			return "0";
		} else {
			return this.validated ? "1" : "2";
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

	public void setHLATypings(HLATyping hla) {
		setBiomarker("HLA Typing");
		setSub_type("HLA Typing");
		Type type = new TypeToken<JsonObject>() {
		}.getType();
		setBiomarker_data(GsonHelper.get().getNewGson().fromJson(hla.toJSON(), type));
	}

	public String getBiomarker() {
		return biomarker;
	}

	public void setBiomarker(String biomarker) {
		this.biomarker = biomarker;
	}

	public List<BiomarkerDiscussion> getDiscussion() {
		if (discussion == null) {
			discussion = new ArrayList<>();
		}
		discussion.sort(Comparator.reverseOrder());
		return discussion;
	}

	public void setDiscussion(List<BiomarkerDiscussion> discussion) {
		this.discussion = discussion;
	}

	public UUID getBiomarker_id() {
		return biomarker_id;
	}

	public void setBiomarker_id(UUID biomarker_id) {
		this.biomarker_id = biomarker_id;
	}

	public Integer getBiomarker_version() {
		return biomarker_version;
	}

	public void setBiomarker_version(Integer biomarker_version) {
		this.biomarker_version = biomarker_version;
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

	public BiomarkerDataTypeEnum getType() {
		return type;
	}

	public void setType(BiomarkerDataTypeEnum type) {
		this.type = type;
	}

	public String getSub_type() {
		return sub_type;
	}

	public void setSub_type(String sub_type) {
		this.sub_type = sub_type;
	}

	public String getBiomarker_group() {
		return biomarker_group;
	}

	public void setBiomarker_group(String biomarker_group) {
		this.biomarker_group = biomarker_group;
	}

	public Boolean getValidated() {
		return validated;
	}

	public void setValidated(Boolean validated) {
		this.validated = validated;
	}

	public String getValidation_user() {
		return validation_user;
	}

	public void setValidation_user(String validation_user) {
		this.validation_user = validation_user;
	}

	public BiomarkerMessageTypeEnum getMessage_type() {
		return message_type;
	}

	public void setMessage_type(BiomarkerMessageTypeEnum message_type) {
		this.message_type = message_type;
	}

	public String getMessage_text() {
		return message_text;
	}

	public void setMessage_text(String message_text) {
		this.message_text = message_text;
	}

	public Boolean getSelected() {
		return selected != null ? selected : false;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected;
	}

	public BiomarkerStateEnum getState() {
		return state;
	}

	public void setState(BiomarkerStateEnum state) {
		this.state = state;
	}

	public String getEntry_user() {
		return entry_user;
	}

	public void setEntry_user(String entry_user) {
		this.entry_user = entry_user;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	public UUID getBiomarker_data_id() {
		return biomarker_data_id;
	}

	public void setBiomarker_data_id(UUID biomarker_data_id) {
		this.biomarker_data_id = biomarker_data_id;
	}

	public Integer getBiomarker_data_version() {
		return biomarker_data_version;
	}

	public void setBiomarker_data_version(Integer biomarker_data_version) {
		this.biomarker_data_version = biomarker_data_version;
	}

	public JsonObject getBiomarker_data() {
		return biomarker_data;
	}

	public void setBiomarker_data(JsonObject biomarker_data) {
		this.biomarker_data = biomarker_data;
	}

	public List<Biomarker> getBiomarker_history() {
		if (biomarker_history == null) {
			biomarker_history = new ArrayList<>();
		}
		biomarker_history.sort(Comparator.reverseOrder());
		return biomarker_history;
	}

	public List<Biomarker> getBiomarkerHistoryFiltered() {
		if (biomarker_history == null) {
			biomarker_history = new ArrayList<>();
		}
		return biomarker_history.stream().filter(a -> a.getState() != BiomarkerStateEnum.SELECTED)
				.sorted(Comparator.reverseOrder()).collect(
						Collectors.toList());
	}

	public void setBiomarker_history(List<Biomarker> biomarker_history) {
		this.biomarker_history = biomarker_history;
	}

	@Override
	public int hashCode() {
		return Objects.hash(biomarker_id, biomarker_version, pid, sample,
				type, sub_type, biomarker_group, biomarker, comment, message_type, message_text,
				biomarker_data);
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
			Biomarker s = (Biomarker) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public int compareTo(Biomarker other) {
if (this.getEntry_date() != other.getEntry_date()) {
	return this.getEntry_date().compareTo(other.getEntry_date());
} else {
	return this.getBiomarker().compareTo(other.getBiomarker());
}
	}

	@Override
	public Biomarker clone() throws CloneNotSupportedException {
		Biomarker clone = (Biomarker) super.clone();
		if (this.getBiomarker_data() != null) {
			clone.setBiomarker_data(this.getBiomarker_data().deepCopy());
		}

		if (this.getBiomarker_history() != null) {
			List<Biomarker> histories = new ArrayList<>();
			for (Biomarker history : this.getBiomarker_history()) {
				histories.add(history.clone());
			}
			clone.setBiomarker_history(histories);
		} else {
			clone.setBiomarker_history(null);
		}

		if (this.getDiscussion() != null) {
			List<BiomarkerDiscussion> comments = new ArrayList<>();
			for (BiomarkerDiscussion comment : this.getDiscussion()) {
				comments.add(comment.clone());
			}
			clone.setDiscussion(comments);
		} else {
			clone.setDiscussion(null);
		}
		return clone;
	}

	public Biomarker getNewestHistoryEntry() {
		return getBiomarker_history() != null && getBiomarker_history().size() > 0 ?
				getBiomarker_history().stream().max(Comparator.comparing(Biomarker::getBiomarker_version)).orElseGet(null) : null;
	}
}
