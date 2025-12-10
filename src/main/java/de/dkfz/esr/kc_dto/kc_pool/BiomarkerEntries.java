package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.IBMEntryTypeEnum;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class BiomarkerEntries extends
		GsonClass implements Cloneable, Comparable<BiomarkerEntries> {

	private IBMEntryTypeEnum type;
	private String stringValue;
	private Float floatValue;
	private Integer integerValue;
	private List<String> arrayValue;
	private Boolean available;
	private Boolean warning;
	private String warning_text;
	private String warning_comment;

	public BiomarkerEntries(IBMEntryTypeEnum type, String stringValue, Float floatValue,
			Integer integerValue, List<String> listValue, Boolean available, Boolean warning,
			String warning_text, String warning_comment) {
		this.type = type;
		this.stringValue = stringValue;
		this.floatValue = floatValue;
		this.integerValue = integerValue;
		this.arrayValue = listValue;
		this.available = available;
		this.warning = warning;
		this.warning_text = warning_text;
		this.warning_comment = warning_comment;
	}

	public BiomarkerEntries(IBMEntryTypeEnum type, String stringValue, Float floatValue,
			Integer integerValue, List<String> listValue, Boolean available, Boolean warning) {
		this.type = type;
		this.stringValue = stringValue;
		this.floatValue = floatValue;
		this.integerValue = integerValue;
		this.arrayValue = listValue;
		this.available = available;
		this.warning = warning;
	}

	public BiomarkerEntries(IBMEntryTypeEnum type, String stringValue, Float floatValue,
			Integer integerValue, List<String> listValue, Boolean available) {
		this.type = type;
		this.stringValue = stringValue;
		this.floatValue = floatValue;
		this.integerValue = integerValue;
		this.arrayValue = listValue;
		this.available = available;
		this.warning = null;
	}

	public BiomarkerEntries() {
	}

	public String getWarning_text() {
		return warning_text;
	}

	public void setWarning_text(String warning_text) {
		this.warning_text = warning_text;
	}

	public String getWarning_comment() {
		return warning_comment;
	}

	public void setWarning_comment(String warning_comment) {
		this.warning_comment = warning_comment;
	}

	public Boolean getWarning() {
		return warning;
	}

	public void setWarning(Boolean warning) {
		this.warning = warning;
	}

	public Boolean getAvailable() {
		return available != null ? available : true;
	}

	public void setAvailable(Boolean available) {
		this.available = available;
	}

	public Boolean getNotAvailable() {
		return !getAvailable();
	}

	public void setNotAvailable(Boolean available) {
		setAvailable(!available);
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(type, stringValue, floatValue,
						integerValue, arrayValue != null ? arrayValue : new ArrayList<>()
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
			BiomarkerEntries s = (BiomarkerEntries) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	public IBMEntryTypeEnum getType() {
		return type;
	}

	public void setType(IBMEntryTypeEnum type) {
		this.type = type;
	}

	public Object getValue() {
		switch (type) {
			case ENTITY:
			case QUALITY:
			case MUT_SIG:
			case INFO:
			case METHYLATION_PREDICTION:
			case METHYLATION_VERSION:
			case METHYLATION_PIPELINE:
				return getStringValue();
			case MSI:
			case TMB:
			case TMBHIGH:
			case ALTSCORE:
			case TELOMERECONTENT:
				return getFloatValue();
			case HRD:
			case LST:
			case PLOIDY:
			case TAI:
			case PURITY:
			case SNVS:
			case INDELS:
			case MUT_SIGS_SCORE:
			case SOMATIC_SCORE:
			case GERMLINE_SCORE:
			case HRD_LST_SCORE:
				return getIntegerValue();
			case MUT_SIGS:
			case IMMUNOTHHERAPY:
			case CELLCYCLE:
			case GERMLINE:
			case SOMATIC:
			case RAS:
			case RTK:
			case DEVELOP:
			case OTHER:
			case MTOR:
			case DNAREPAIR:
				return getArrayValue();
			default:
				return null;
		}
	}

	public List<String> getArrayValue() {
		return arrayValue;
	}

	public void setArrayValue(List<String> arrayValue) {
		this.arrayValue = arrayValue;
	}

	public String getArrayValueAsCommaSeparatedString() {
		return this.arrayValue != null ? arrayValue.stream()
				.map(String::valueOf)
				.map(String::trim)
				.collect(Collectors.joining(", ")) : "";
	}

	public void setArrayValueAsCommaSeparatedString(String arrayValue) {
		this.arrayValue = new ArrayList<String>(Arrays.asList(arrayValue.split(", "))).stream()
				.map(
						String::trim).collect(
						Collectors.toList());
	}

	public String getArrayValueAsHTMLString() {
		return this.arrayValue != null ? arrayValue.stream()
				.map(String::valueOf)
				.map(String::trim)
				.collect(Collectors.joining("<br/>")) : "";
	}

	public void setArrayValueAsHTMLString(String arrayValue) {
		this.arrayValue = new ArrayList<String>(Arrays.asList(arrayValue.split("</p><p>"))).stream()
				.map(
						String::trim).collect(
						Collectors.toList());
	}

	public Float getFloatValue() {
		return floatValue;
	}

	public void setFloatValue(Float floatValue) {
		this.floatValue = floatValue;
	}

	public float getFloatValueRounded() {
		DecimalFormat df = new DecimalFormat("#.##");
		df.setRoundingMode(RoundingMode.CEILING);
		return floatValue != null ? Float.parseFloat(df.format(floatValue)) : 0.0F;
	}

	public Integer getIntegerValue() {
		return integerValue;
	}

	public void setIntegerValue(Integer integerValue) {
		this.integerValue = integerValue;
	}

	public String getStringValue() {
		return stringValue;
	}

	public void setStringValue(String stringValue) {
		this.stringValue = stringValue;
	}

	@Override
	public int compareTo(BiomarkerEntries other) {
		return this.getType().compareTo(other.getType());
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
