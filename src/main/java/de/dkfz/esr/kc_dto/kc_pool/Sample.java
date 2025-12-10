package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sample extends GsonClass implements Comparable<Sample> {

	private String pid;
	private String sample;
	private String sequencing;
	private Boolean sequenced;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	private transient boolean selected;

	public Sample(String pid, String sample, String sequencing, Boolean sequenced,
			LocalDateTime documentation_date, LocalDateTime entry_date) {
		this.pid = pid;
		this.sample = sample;
		this.sequencing = sequencing;
		this.sequenced = sequenced;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
		this.selected = true;
	}

	public boolean isSelected() {
		return selected;
	}

	public Sample() {
		this.selected = true;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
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

	public String getSequencing() {
		return sequencing;
	}

	public void setSequencing(String sequencing) {
		this.sequencing = sequencing;
	}

	public Boolean getSequenced() {
		return sequenced;
	}

	public void setSequenced(Boolean sequenced) {
		this.sequenced = sequenced;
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
		return getSample() +
				((getSequencing() != null && !getSequencing().isEmpty()) ? "-" + getSequencing() : "");
	}

	public String getNameWithDate(String dateformat) {
		String name = getSample() + ((getSequencing() != null && !getSequencing().isEmpty()) ? "-"
				+ getSequencing() : "");
		if (getDocumentation_date() != null) {
			return name + " (" + DateTimeFormatter.ofPattern(dateformat).format(getDocumentation_date())
					+ ")";
		} else {
			return name;
		}
	}

	@Override
	public int compareTo(Sample o) {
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
