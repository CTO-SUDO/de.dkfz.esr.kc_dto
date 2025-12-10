package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.StudyAvailabilityEnum;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class RecommendationTrial extends GsonClass implements Cloneable,
		Comparable<RecommendationTrial> {

	private UUID trial_id;
	private String nct_id;
	private String trial;
	private String url;
	private String description;
	private StudyAvailabilityEnum availability;
	private String user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public RecommendationTrial() {
	}

	public RecommendationTrial(UUID trial_id, String trial, String url, String description,
			String nct_id,
			StudyAvailabilityEnum availability, String user, LocalDateTime date) {
		this.trial_id = trial_id;
		this.trial = trial;
		this.url = url;
		this.description = description;
		this.nct_id = nct_id;
		this.availability = availability;
		this.user = user;
		this.date = date;
	}

	public UUID getTrial_id() {
		return trial_id;
	}

	public void setTrial_id(UUID trial_id) {
		this.trial_id = trial_id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getName() {
		return nct_id + " (" + trial + "): " + description;
	}

	public void setName(String name) {
		if (name.contains("(") && name.contains(")")) {
			this.nct_id = name.split("\\(")[0].trim();
			this.trial = name.split("\\(")[1].trim().split("\\)")[0].trim();
			this.description = name.split("\\(")[1].trim().split("\\):")[1].trim();
		} else {
			this.trial = name;
		}
	}

	public String getTrial() {
		return trial;
	}

	public void setTrial(String trial) {
		this.trial = trial;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getNct_id() {
		return nct_id;
	}

	public void setNct_id(String nct_id) {
		this.nct_id = nct_id;
	}

	public StudyAvailabilityEnum getAvailability() {
		return availability;
	}

	public void setAvailability(StudyAvailabilityEnum availability) {
		this.availability = availability;
	}

	@Override
	public int compareTo(RecommendationTrial other) {
		return this.getTrial().compareTo(other.getTrial());
	}

	@Override
	public int hashCode() {
		return Objects.hash(trial_id, trial, url, description, nct_id, availability, date);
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
			RecommendationTrial s = (RecommendationTrial) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public RecommendationTrial clone() throws CloneNotSupportedException {
		return (RecommendationTrial) super.clone();
	}

	public boolean isEditable(String user) {
		return Objects.equals(this.user, user);
	}
}
