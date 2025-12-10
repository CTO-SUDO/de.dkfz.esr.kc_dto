package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.enums.IBMEntryTypeEnum;
import de.dkfz.esr.kc_dto.enums.IBMTypeEnum;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import org.jsoup.Jsoup;

public class IntegratedBiomarkerData extends
		GsonClass implements Cloneable, Comparable<IntegratedBiomarkerData> {

	private UUID id;
	private String pid;
	private String biosample_id;
	private UUID biomarker_id;
	private IBMTypeEnum type;
	private String name;
	private List<BiomarkerEntries> entries;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;
	private String user;
	private String comment;
	private Boolean biomarker;
	private Boolean warning;

	public IntegratedBiomarkerData(UUID id, UUID biomarker_id, String biosample_id,
			IBMTypeEnum type, String name, List<BiomarkerEntries> entries, LocalDateTime date,
			String user, String comment, String pid, Boolean warning) {
		if (id == null) {
			this.id = UUID.nameUUIDFromBytes(
					(IntegratedBiomarkerData.class.toString() + new Random().nextFloat()
							+ LocalDateTime.now() + biosample_id + type.toString() +
							date.toString()).getBytes());
		} else {
			this.id = id;
		}
		this.biosample_id = biosample_id;
		this.type = type;
		this.name = name;
		this.entries = entries;
		this.date = date;
		this.user = user;
		this.comment = comment;
		this.biomarker_id = biomarker_id;
		this.pid = pid;
		this.warning = warning;
	}

	public IntegratedBiomarkerData(UUID id, UUID biomarker_id, String biosample_id,
			IBMTypeEnum type, String name, List<BiomarkerEntries> entries, LocalDateTime date,
			String user, String comment, String pid, Boolean biomarker, Boolean warning) {
		if (id == null) {
			this.id = UUID.nameUUIDFromBytes(
					(IntegratedBiomarkerData.class.toString() + new Random().nextFloat()
							+ LocalDateTime.now() + biosample_id + type.toString() +
							date.toString()).getBytes());
		} else {
			this.id = id;
		}
		this.biosample_id = biosample_id;
		this.type = type;
		this.name = name;
		this.entries = entries;
		this.date = date;
		this.user = user;
		this.comment = comment;
		this.biomarker_id = biomarker_id;
		this.pid = pid;
		this.biomarker = biomarker;
		this.warning = warning;
	}

	public IntegratedBiomarkerData() {
	}

	public Boolean getWarning() {
		return warning;
	}

	public void setWarning(Boolean warning) {
		this.warning = warning;
	}

	public boolean isP_Tag() {
		if (getType() != IBMTypeEnum.TOPART) {
			return false;
		}

		int mutSig = getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue() == null
				? 0
				: getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue();
		int hrdLst = getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() == null
				? 0
				: getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue();
		int somatic = getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue() == null
				? 0
				: getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue();
		int germline = getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue() == null
				? 0
				: getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue();

		return (mutSig > 0 || hrdLst > 0) && ((mutSig + hrdLst + somatic + germline) == 3);
	}

	public BiomarkerEntries getEntryByType(IBMEntryTypeEnum type) {
		if (entries.stream().anyMatch(a -> a.getType().equals(type))) {
			return entries.stream().filter(a -> a.getType().equals(type)).findFirst().orElse(null);
		} else {
			return new BiomarkerEntries(type, "", 0.0F, 0, new ArrayList<>(), true);
		}
	}

	public Boolean getBiomarker() {
		return biomarker != null ? biomarker : false;
	}

	public void setBiomarker(Boolean biomarker) {
		this.biomarker = biomarker;
	}


	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public UUID getBiomarker_id() {
		return biomarker_id;
	}

	public void setBiomarker_id(UUID biomarker_id) {
		this.biomarker_id = biomarker_id;
	}

	public String getBiosample_id() {
		return biosample_id;
	}

	public void setBiosample_id(String biosample_id) {
		this.biosample_id = biosample_id;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNameWithoutTags() {
		return Jsoup.parse(name).text();
	}

	public List<BiomarkerEntries> getEntries() {
		return entries;
	}

	public void setEntries(List<BiomarkerEntries> entries) {
		this.entries = entries;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public IBMTypeEnum getType() {
		return type;
	}

	public void setType(IBMTypeEnum type) {
		this.type = type;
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
				.hash(id, biomarker_id, biosample_id,
						type, name, entries != null ? entries : new ArrayList<>(),
						user, comment, pid
				);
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
			IntegratedBiomarkerData s = (IntegratedBiomarkerData) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public int compareTo(IntegratedBiomarkerData other) {
		return this.getDate().compareTo(other.getDate());
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		IntegratedBiomarkerData clone = (IntegratedBiomarkerData) super.clone();

		ArrayList<BiomarkerEntries> entries = new ArrayList<>();
		for (BiomarkerEntries entry : getEntries()) {
			entries.add((BiomarkerEntries) entry.clone());
		}
		clone.setEntries(entries);
		return clone;
	}

	public int totalTopArtScore() {
		int hrd = getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue() == null
				? 0
				: getEntryByType(IBMEntryTypeEnum.HRD_LST_SCORE).getIntegerValue();
		int germline =
				getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue() == null
						? 0
						: getEntryByType(IBMEntryTypeEnum.GERMLINE_SCORE).getIntegerValue();
		int mutSigs =
				getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue() == null
						? 0
						: getEntryByType(IBMEntryTypeEnum.MUT_SIGS_SCORE).getIntegerValue();
		int somatic =
				getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue() == null
						? 0
						: getEntryByType(IBMEntryTypeEnum.SOMATIC_SCORE).getIntegerValue();

		return hrd + germline + mutSigs + somatic;
	}

	public Float getTMBHigh() {
		return getEntryByType(IBMEntryTypeEnum.TMBHIGH) != null
				&& getEntryByType(IBMEntryTypeEnum.TMBHIGH).getFloatValue() != null
				? getEntryByType(IBMEntryTypeEnum.TMBHIGH).getFloatValue() : 100F;
	}

	public Float getMutationalLoad() {
		if (getEntryByType(IBMEntryTypeEnum.TMB) != null
				&& getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue() != null) {
			return getEntryByType(IBMEntryTypeEnum.TMB).getFloatValue();
		}
		return -1F;
	}

	public Boolean isMLoadInRange() {
		return getMutationalLoad() <= getTMBHigh();
	}

}
