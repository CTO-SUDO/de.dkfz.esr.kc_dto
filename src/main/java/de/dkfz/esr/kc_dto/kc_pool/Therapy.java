package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.UUID;

public class Therapy extends GsonClass implements Comparable<Therapy> {

	private UUID id;
	private String pid;
	private String sample;
	private String therapy;
	private String cycles;
	private String response;
	private String best_response;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime therapy_start;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime therapy_end;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime best_response_start;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime best_response_end;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public Therapy() {
	}

	public Therapy(UUID id, String pid, String sample, String therapy, String cycles, String response,
			String best_response, LocalDateTime therapy_start, LocalDateTime therapy_end,
			LocalDateTime best_response_start, LocalDateTime best_response_end,
			LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.therapy = therapy;
		this.cycles = cycles;
		this.response = response;
		this.best_response = best_response;
		this.therapy_start = therapy_start;
		this.therapy_end = therapy_end;
		this.best_response_start = best_response_start;
		this.best_response_end = best_response_end;
		this.entry_date = entry_date;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getSample() {
		return sample != null ? sample : "";
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getTherapy() {
		return therapy;
	}

	public void setTherapy(String therapy) {
		this.therapy = therapy;
	}

	public String getCycles() {
		return cycles;
	}

	public void setCycles(String cycles) {
		this.cycles = cycles;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public String getBest_response() {
		return best_response;
	}

	public void setBest_response(String best_response) {
		this.best_response = best_response;
	}

	public LocalDateTime getTherapy_start() {
		return therapy_start;
	}

	public void setTherapy_start(LocalDateTime therapy_start) {
		this.therapy_start = therapy_start;
	}

	public LocalDateTime getTherapy_end() {
		return therapy_end;
	}

	public void setTherapy_end(LocalDateTime therapy_end) {
		this.therapy_end = therapy_end;
	}

	public LocalDateTime getBest_response_start() {
		return best_response_start;
	}

	public void setBest_response_start(LocalDateTime best_response_start) {
		this.best_response_start = best_response_start;
	}

	public LocalDateTime getBest_response_end() {
		return best_response_end;
	}

	public void setBest_response_end(LocalDateTime best_response_end) {
		this.best_response_end = best_response_end;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	public String getName() {
		return getTherapy() != null && !getTherapy().isEmpty() ? getTherapy() : "";
	}

	@Override
	public int compareTo(Therapy o) {
		if (getTherapy_start() == null || o.getTherapy_start() == null) {
			return 0;
		}
		return getTherapy_start().compareTo(o.getTherapy_start());
	}

}

