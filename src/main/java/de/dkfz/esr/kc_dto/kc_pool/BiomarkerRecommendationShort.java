package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;
import java.util.UUID;

public class BiomarkerRecommendationShort extends GsonClass implements Cloneable {

	private UUID recommendation_id;
	private UUID biomarker_id;
	private String user;
	private EvidenceBases evidences;
	private String pid;

	public BiomarkerRecommendationShort(UUID recommendation_id,
			UUID biomarker_id, EvidenceBases evidences, String user, String pid) {
		this.recommendation_id = recommendation_id;
		this.biomarker_id = biomarker_id;
		this.evidences = evidences;
		this.user = user;
		this.pid = pid;
	}

	public BiomarkerRecommendationShort() {
	}

	public UUID getRecommendation_id() {
		return recommendation_id;
	}

	public void setRecommendation_id(UUID recommendation_id) {
		this.recommendation_id = recommendation_id;
	}

	public UUID getBiomarker_id() {
		return biomarker_id;
	}

	public void setBiomarker_id(UUID biomarker_id) {
		this.biomarker_id = biomarker_id;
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

	public EvidenceBases getEvidences() {
		return evidences;
	}

	public void setEvidences(EvidenceBases evidences) {
		this.evidences = evidences;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(evidences != null ? evidences.hashCode() : null, biomarker_id, recommendation_id);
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
			BiomarkerRecommendationShort s = (BiomarkerRecommendationShort) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public BiomarkerRecommendationShort clone() throws CloneNotSupportedException {
		BiomarkerRecommendationShort clone = (BiomarkerRecommendationShort) super.clone();

		clone.setEvidences(
				this.getEvidences() != null ? this.getEvidences().clone() : null);

		return clone;
	}

}
