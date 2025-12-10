package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

public class BiomarkerRecommendation extends GsonClass implements Cloneable {

	private Recommendation recommendation;
	private BiomarkerData biomarker;
	private String user;
	private EvidenceBases evidences;
	private String pid;

	public BiomarkerRecommendation(Recommendation recommendation,
			BiomarkerData biomarker, EvidenceBases evidences, String user, String pid) {
		this.recommendation = recommendation;
		this.biomarker = biomarker;
		this.evidences = evidences;
		this.user = user;
		this.pid = pid;
	}

	public BiomarkerRecommendation() {
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public Recommendation getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(Recommendation recommendation) {
		this.recommendation = recommendation;
	}

	public BiomarkerData getBiomarker() {
		return biomarker;
	}

	public void setBiomarker(BiomarkerData biomarker) {
		this.biomarker = biomarker;
	}

	public EvidenceBases getEvidences() {
		return evidences;
	}

	public void setEvidences(EvidenceBases evidences) {
		this.evidences = evidences;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(evidences != null ? evidences.hashCode() : null,
						recommendation != null ? recommendation.hashCode() : null,
						biomarker != null ? biomarker.hashCode() : null);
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
			BiomarkerRecommendation s = (BiomarkerRecommendation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public BiomarkerRecommendation clone() throws CloneNotSupportedException {
		BiomarkerRecommendation clone = (BiomarkerRecommendation) super.clone();

		clone.setRecommendation(
				this.getRecommendation() != null ? this.getRecommendation().clone() : null);

		clone.setBiomarker(
				this.getBiomarker() != null ? this.getBiomarker().clone() : null);

		clone.setEvidences(
				this.getEvidences() != null ? this.getEvidences().clone() : null);

		return clone;
	}

}
