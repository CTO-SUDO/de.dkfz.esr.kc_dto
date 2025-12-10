package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class EvidenceBases extends GsonClass implements Cloneable {

	private List<EvidenceBase> references;
	private List<EvidenceBase> generals;
	private List<EvidenceBase> findings;

	public EvidenceBases() {
		this.references = new ArrayList<>();
		this.generals = new ArrayList<>();
		this.findings = new ArrayList<>();
	}

	public EvidenceBases(List<EvidenceBase> references,
			List<EvidenceBase> generals,
			List<EvidenceBase> findings) {
		this.references = references;
		this.generals = generals;
		this.findings = findings;
	}

	public boolean isEmpty() {
		return !(references.size() > 0 || generals.size() > 0 || findings.size() > 0);
	}

	public List<EvidenceBase> getUniqueFindings() {
		return this.findings.stream().distinct().sorted().collect(Collectors.toList());
	}

	public List<EvidenceBase> getUniqueReferences() {
		return this.references.stream().distinct().sorted().collect(Collectors.toList());
	}

	public List<EvidenceBase> getUniqueGenerals() {
		return this.generals.stream().distinct().sorted().collect(Collectors.toList());
	}

	public List<EvidenceBase> getReferences() {
		if (references == null) {
			references = new ArrayList<>();
		}
		references.sort(null);
		return references;
	}

	public void setReferences(List<EvidenceBase> references) {
		this.references = references;
	}

	public List<EvidenceBase> getGenerals() {
		if (references == null) {
			generals = new ArrayList<>();
		}
		generals.sort(null);
		return generals;
	}

	public void setGenerals(List<EvidenceBase> generals) {
		this.generals = generals;
	}

	public List<EvidenceBase> getFindings() {
		if (findings == null) {
			findings = new ArrayList<>();
		}
		findings.sort(null);
		return findings;
	}

	public void setFindings(List<EvidenceBase> findings) {
		this.findings = findings;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(getReferences(), getGenerals(), getFindings());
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
			EvidenceBases s = (EvidenceBases) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public EvidenceBases clone() throws CloneNotSupportedException {
		EvidenceBases clone = (EvidenceBases) super.clone();

		if (this.getReferences() != null) {
			List<EvidenceBase> refEvidenceBases = new ArrayList<>();
			for (EvidenceBase refEvidenceBase : this.getReferences()) {
				refEvidenceBases.add(refEvidenceBase.clone());
			}
			clone.setReferences(refEvidenceBases);
		} else {
			clone.setReferences(null);
		}

		if (this.getGenerals() != null) {
			List<EvidenceBase> genEvidences = new ArrayList<>();
			for (EvidenceBase genEvidence : this.getGenerals()) {
				genEvidences.add(genEvidence.clone());
			}
			clone.setGenerals(genEvidences);
		} else {
			clone.setGenerals(null);
		}

		if (this.getFindings() != null) {
			List<EvidenceBase> findEvidences = new ArrayList<>();
			for (EvidenceBase findEvidence : this.getFindings()) {
				findEvidences.add(findEvidence.clone());
			}
			clone.setFindings(findEvidences);
		} else {
			clone.setFindings(null);
		}

		return clone;
	}
}
