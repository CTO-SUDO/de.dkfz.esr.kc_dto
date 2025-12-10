package de.dkfz.esr.kc_dto.biomarker;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class TopArt extends GsonClass implements IBiomarkerType,
		Comparable<TopArt> {

	private UUID id;
	private String pid;
	private String sample;
	private String text;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime documentation_date;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;

	private List<String> signatures;
	private Integer signatures_score;
	private List<String> somatic;
	private Integer somatic_score;
	private List<String> germline;
	private Integer germline_score;
	private Integer hrd;
	private Integer tai;
	private Integer lst;
	private Integer hrd_lst_score;

	public TopArt(UUID id, String pid, String sample, String text, LocalDateTime documentation_date,
			LocalDateTime entry_date, List<String> signatures, Integer signatures_score,
			List<String> somatic, Integer somatic_score, List<String> germline, Integer germline_score,
			Integer hrd, Integer tai, Integer lst, Integer hrd_lst_score) {
		this.id = id;
		this.pid = pid;
		this.sample = sample;
		this.text = text;
		this.documentation_date = documentation_date;
		this.entry_date = entry_date;
		this.signatures = signatures;
		this.signatures_score = signatures_score;
		this.somatic = somatic;
		this.somatic_score = somatic_score;
		this.germline = germline;
		this.germline_score = germline_score;
		this.hrd = hrd;
		this.tai = tai;
		this.lst = lst;
		this.hrd_lst_score = hrd_lst_score;
	}

	public TopArt() {
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public boolean isP_Tag() {
		int mutSig = getSignatures_score() == null ? 0 : getSignatures_score();
		int hrdLst = getHrd_lst_score() == null ? 0 : getHrd_lst_score();
		int somatic = getSomatic_score() == null ? 0 : getSomatic_score();
		int germline = getGermline_score() == null ? 0 : getGermline_score();

		return (mutSig > 0 || hrdLst > 0) && ((mutSig + hrdLst + somatic + germline) == 3);
	}

	public String getTotalScore() {
		int mutSig = getSignatures_score() == null ? 0 : getSignatures_score();
		int hrdLst = getHrd_lst_score() == null ? 0 : getHrd_lst_score();
		int somatic = getSomatic_score() == null ? 0 : getSomatic_score();
		int germline = getGermline_score() == null ? 0 : getGermline_score();

		return (mutSig + hrdLst + somatic + germline) + (isP_Tag() ? " P" : "");
	}

	public List<String> getSignatures() {
		return signatures;
	}

	public void setSignatures(List<String> signatures) {
		this.signatures = signatures;
	}

	public Integer getSignatures_score() {
		return signatures_score;
	}

	public void setSignatures_score(Integer signatures_score) {
		this.signatures_score = signatures_score;
	}

	public List<String> getSomatic() {
		return somatic;
	}

	public void setSomatic(List<String> somatic) {
		this.somatic = somatic;
	}

	public Integer getSomatic_score() {
		return somatic_score;
	}

	public void setSomatic_score(Integer somatic_score) {
		this.somatic_score = somatic_score;
	}

	public List<String> getGermline() {
		return germline;
	}

	public void setGermline(List<String> germline) {
		this.germline = germline;
	}

	public Integer getGermline_score() {
		return germline_score;
	}

	public void setGermline_score(Integer germline_score) {
		this.germline_score = germline_score;
	}

	public Integer getHrd() {
		return hrd;
	}

	public void setHrd(Integer hrd) {
		this.hrd = hrd;
	}

	public Integer getTai() {
		return tai;
	}

	public void setTai(Integer tai) {
		this.tai = tai;
	}

	public Integer getLst() {
		return lst;
	}

	public void setLst(Integer lst) {
		this.lst = lst;
	}

	public Integer getHrd_lst_score() {
		return hrd_lst_score;
	}

	public void setHrd_lst_score(Integer hrd_lst_score) {
		this.hrd_lst_score = hrd_lst_score;
	}

	public Boolean getHrd_available() {
		return getHrd() != null;
	}

	public void setHrd_available(Boolean hrd_available) {
		if (hrd_available) {
			if (getHrd() == null) {
				setHrd(0);
			}
		} else {
			setHrd(null);
		}
	}

	public Boolean getLst_available() {
		return getLst() != null;
	}

	public void setLst_available(Boolean lst_available) {
		if (lst_available) {
			if (getLst() == null) {
				setLst(0);
			}
		} else {
			setLst(null);
		}
	}

	public Boolean getTai_available() {
		return getTai() != null;
	}

	public void setTai_available(Boolean tai_available) {
		if (tai_available) {
			if (getTai() == null) {
				setTai(0);
			}
		} else {
			setTai(null);
		}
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
		return "TopArt: " + getTotalScore();
	}

	public String getSignaturesHTML() {
		return getArrayValueAsHTMLString(getSignatures());
	}

	public void setSignaturesHTML(String arrayValue) {
		setSignatures(setArrayValueAsHTMLString(arrayValue));
	}

	public String getSomaticHTML() {
		return getArrayValueAsHTMLString(getSomatic());
	}

	public void setSomaticHTML(String arrayValue) {
		setSomatic(setArrayValueAsHTMLString(arrayValue));
	}

	public String getGermlineHTML() {
		return getArrayValueAsHTMLString(getGermline());
	}

	public void setGermlineHTML(String arrayValue) {
		setGermline(setArrayValueAsHTMLString(arrayValue));
	}

	private String getArrayValueAsHTMLString(List<String> arrayValue) {
		return arrayValue != null ? arrayValue.stream()
				.map(String::valueOf)
				.map(String::trim)
				.collect(Collectors.joining("<br/>")) : "";
	}

	private List<String> setArrayValueAsHTMLString(String arrayValue) {
		return new ArrayList<String>(Arrays.asList(arrayValue.split("</p><p>"))).stream()
				.map(
						String::trim).collect(
						Collectors.toList());
	}

	@Override
	public int compareTo(TopArt o) {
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
