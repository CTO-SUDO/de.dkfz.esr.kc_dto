package de.dkfz.esr.kc_dto.biomarker;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;

public class HLATyping extends GsonClass implements IBiomarkerType, Comparable<HLATyping> {

	private UUID id;
	private String pid;
	private String sample;

	private TreeMap<String, HLATypingSample> hla_typing;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	public HLATyping(UUID id, String pid, String sample,
			TreeMap<String, HLATypingSample> hla_typing,
			LocalDateTime documentation_date, LocalDateTime entry_date) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.hla_typing = hla_typing;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
	}

	public HLATyping() {
	}

	public String getName() {
		return "HLA Typings";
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
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public TreeMap<String, HLATypingSample> getHla_typing() {
		if (hla_typing == null) {
			hla_typing = new TreeMap<>();
		}
		return hla_typing;
	}

	public void setHla_typing(
			TreeMap<String, HLATypingSample> hla_typing) {
		this.hla_typing = hla_typing;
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

	public List<String> getAllele() {
		return new ArrayList<>(getHla_typing().keySet());
	}

	public List<String> getSamples() {
		List<String> samples =
				getHla_typing() != null && getAllele() != null && getAllele().size() > 0 ?
						new ArrayList<>(getHla_typing().get(getAllele().get(0)).getHla_samples().keySet())
						: new ArrayList<>();
		samples.sort(null);
		return samples;
	}

	@Override
	public int compareTo(HLATyping o) {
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
