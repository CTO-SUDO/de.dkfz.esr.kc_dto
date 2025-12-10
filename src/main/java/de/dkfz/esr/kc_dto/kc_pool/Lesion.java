package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.UUID;

public class Lesion extends GsonClass implements Comparable<Lesion> {

	private UUID id;
	private String pid;
	private String sample;
	private String lesion;
	private String lesion_type;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public Lesion(UUID id, String pid, String sample, String lesion, String lesion_type,
			LocalDateTime documentation_date, LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.lesion = lesion;
		this.lesion_type = lesion_type;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
	}

	public Lesion() {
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

	public String getLesion() {
		return lesion;
	}

	public void setLesion(String lesion) {
		this.lesion = lesion;
	}

	public String getLesion_type() {
		return lesion_type;
	}

	public void setLesion_type(String lesion_type) {
		this.lesion_type = lesion_type;
	}

	public LocalDateTime getDocumentation_date() {
		return documentation_date;
	}

	public void setDocumentation_date(LocalDateTime documentation_date) {
		this.documentation_date = documentation_date;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	public String getName() {
		return getLesion() != null && !getLesion().isEmpty() ? (
				getLesion() + (getLesion_type() != null && !getLesion_type().isEmpty() ? " ("
						+ getLesion_type() + ")" : ""))
				: (getLesion_type() != null && !getLesion_type().isEmpty() ?
						getLesion_type() : "");
	}

	@Override
	public int compareTo(Lesion o) {
		LocalDateTime ownDate =
				getDocumentation_date() != null ? getDocumentation_date() : getEntry_date();
		LocalDateTime extDate =
				o.getDocumentation_date() != null ? o.getDocumentation_date() : o.getEntry_date();
		if (ownDate == null || extDate == null
		) {
			return 0;
		}
		return ownDate.compareTo(extDate);
	}
}
