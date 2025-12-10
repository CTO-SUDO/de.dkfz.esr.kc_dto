package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.math.BigDecimal;
import java.util.Objects;

public class EvidenceLevel extends GsonClass implements Cloneable, Comparable<EvidenceLevel> {

	private String evidence_level;
	private BigDecimal score;
	private String source;
	private String text;

	public EvidenceLevel(String evidence_level, BigDecimal score, String source, String text) {
		this.evidence_level = evidence_level;
		this.score = score;
		this.source = source;
		this.text = text;
	}

	public EvidenceLevel() {
	}

	public String getName() {
		return evidence_level != null && !evidence_level.isEmpty() ? evidence_level + " (" + source
				+ ")" : "";
	}

	public String getEvidence_level() {
		return evidence_level;
	}

	public void setEvidence_level(String evidence_level) {
		this.evidence_level = evidence_level;
	}

	public BigDecimal getScore() {
		return score;
	}

	public void setScore(BigDecimal score) {
		this.score = score;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public float getScoreFloat() {
		return score != null ? score.floatValue() : -1000.0F;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	@Override
	public int hashCode() {
		return Objects.hash(evidence_level, source);
	}

	@Override
	public EvidenceLevel clone() throws CloneNotSupportedException {
		return (EvidenceLevel) super.clone();
	}

	public int compareTo(EvidenceLevel other) {
		return Float.compare(getScoreFloat(), other.getScoreFloat());
	}

	@Override
	public boolean equals(Object o) {
		if (o == null) {
			return false;
		} else {
			return this.hashCode() == o.hashCode();
		}
	}
}
