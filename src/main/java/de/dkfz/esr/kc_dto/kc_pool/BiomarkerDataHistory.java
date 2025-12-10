package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

public class BiomarkerDataHistory extends
		GsonClass implements Comparable<BiomarkerDataHistory> {

	private UUID id;
	private String pid;
	private Boolean used;
	private String user;
	private String action;

	private Boolean validated;
	private String validation_user;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime validation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime change_date;

	public BiomarkerDataHistory(UUID id, String pid, String action, Boolean used, String user,
			Boolean validated, String validation_user,
			LocalDateTime validation_date, LocalDateTime changed) {
		this.id = id;
		this.pid = pid;
		this.used = used;
		this.user = user;
		this.validated = validated;
		this.validation_user = validation_user;
		this.validation_date = validation_date;
		this.action = action;
		this.change_date = changed;
	}

	public BiomarkerDataHistory() {
	}

	public boolean isQC() {
		return (getAction() != null && getAction().equalsIgnoreCase("changed qc"));
	}

	public String getActingUser() {
		return isQC() ? getValidation_user() : getUser();
	}

	public LocalDateTime getActingDate() {
		return isQC() ? getValidation_date() : getChange_date();
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public LocalDateTime getChange_date() {
		return change_date;
	}

	public void setChange_date(LocalDateTime change_date) {
		this.change_date = change_date;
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

	public String getFormattedValidationDate() {
		return this.validation_date != null ? this.validation_date.format(
				DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")) : null;
	}

	public String getFormattedChangeDate() {
		return this.change_date != null ? this.change_date.format(
				DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")) : null;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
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

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(id, pid, action, change_date
				);
	}

	@Override
	public int compareTo(BiomarkerDataHistory other) {
		return this.getChange_date().compareTo(other.getChange_date());
	}
}
