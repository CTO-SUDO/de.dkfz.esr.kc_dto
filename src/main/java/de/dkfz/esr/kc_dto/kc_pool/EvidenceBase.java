package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.EvidenceBaseSourceTypeEnum;
import de.dkfz.esr.kc_dto.enums.EvidenceStateEnum;
import de.dkfz.esr.kc_dto.kdb.WDB_Reference;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EvidenceBase extends GsonClass implements Cloneable, Comparable<EvidenceBase> {

	private EvidenceStateEnum evidence_state;
	private String report_text;
	private String cumulated_evidence;
	private List<WDB_Reference> references;

	private String source_id;

	private EvidenceBaseSourceTypeEnum source_type;

	private Integer index;

	public EvidenceBase(EvidenceStateEnum evidence_state, String report_text,
						String cumulated_evidence,
						List<WDB_Reference> references, Integer index) {
		this.evidence_state = evidence_state;
		this.report_text = report_text;
		this.cumulated_evidence = cumulated_evidence;
		this.references = references;
		this.index = index;
	}

	public EvidenceBase(EvidenceStateEnum evidence_state, String report_text,
						String cumulated_evidence,
						List<WDB_Reference> references, String source_id, EvidenceBaseSourceTypeEnum source_type,
						Integer index) {
		this.evidence_state = evidence_state;
		this.report_text = report_text;
		this.cumulated_evidence = cumulated_evidence;
		this.references = references;
		this.source_id = source_id;
		this.source_type = source_type;
		this.index = index;
	}

	public Integer getIndex() {
		return index != null ? index : 0;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public EvidenceBase() {
		references = new ArrayList<>();
	}

	public EvidenceBaseSourceTypeEnum getSource_type() {
		return source_type;
	}

	public void setSource_type(EvidenceBaseSourceTypeEnum source_type) {
		this.source_type = source_type;
	}

	public String getSource_id() {
		return source_id;
	}

	public void setSource_id(String source_id) {
		this.source_id = source_id;
	}

	public Document getReportTextJsoupDocument() {
		return report_text != null ? Jsoup.parse(report_text) : null;
	}

	public String getReportTextBody() {
		return report_text != null ? Jsoup.parse(report_text).body().toString().replace("<body>", "")
				.replace("</body>", "") : "";
	}

	public String getTextShort(int size) {
		if (report_text != null && Jsoup.parse(report_text).text().length() > 50) {
			return
					Jsoup.parse(report_text).text()
							.substring(0, Math.min(Jsoup.parse(report_text).text().length(), size))
							.trim() + " ...";
		} else {
			return report_text != null ? Jsoup.parse(report_text).text().trim() : "";
		}
	}

	public boolean isNotEmpty() {
		return evidence_state != null || (report_text != null && !report_text.isEmpty()) ||
				(cumulated_evidence != null && !cumulated_evidence.isEmpty()) || isReferencesNotEmpty();
	}

	public boolean isReferencesNotEmpty() {
		return references != null
				&& references.size() > 0 &&
				references.stream().anyMatch(WDB_Reference::isNotEmpty);
	}

	public EvidenceStateEnum getEvidence_state() {
		return evidence_state;
	}

	public void setEvidence_state(EvidenceStateEnum evidence_state) {
		this.evidence_state = evidence_state;
	}

	public String getReport_text() {
		return report_text;
	}

	public void setReport_text(String report_text) {
		this.report_text = report_text;
	}

	public String getReport_textWithoutTags() {
		return report_text != null ? Jsoup.parse(report_text).text() : "";
	}

	public String getCumulated_evidence() {
		return cumulated_evidence;
	}

	public void setCumulated_evidence(
			String cumulated_evidence) {
		this.cumulated_evidence = cumulated_evidence;
	}

	public List<WDB_Reference> getReferences() {
		if (references == null) {
			references = new ArrayList<>();
		}
		references.sort(null);
		return references;
	}

	public void setReferences(List<WDB_Reference> references) {
		this.references = references;
	}

	@Override
	public int compareTo(EvidenceBase other) {
		return this.getIndex().compareTo(other.getIndex());
	}

	@Override
	public int hashCode() {
		return Objects.hash(evidence_state, getReport_textWithoutTags());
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
			EvidenceBase s = (EvidenceBase) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public EvidenceBase clone() throws CloneNotSupportedException {
		EvidenceBase clone = (EvidenceBase) super.clone();

		if (this.getReferences() != null) {
			List<WDB_Reference> references = new ArrayList<>();
			for (WDB_Reference reference : this.getReferences()) {
				references.add(reference.clone());
			}
			clone.setReferences(references);
		} else {
			clone.setReferences(null);
		}

		return clone;
	}
}

