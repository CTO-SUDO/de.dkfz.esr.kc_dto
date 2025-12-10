package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.AssignedRecommendationsEnum;
import de.dkfz.esr.kc_dto.enums.EvidenceStateEnum;
import java.util.ArrayList;
import java.util.List;

public class AssignedRecommendations extends GsonClass {

	private List<ShortRecomendation> recommendations;
	private AssignedRecommendationsEnum type;
	private EvidenceStateEnum evidence_state;

	public AssignedRecommendations() {
		this.recommendations = new ArrayList<>();
		this.type = null;
		this.evidence_state = EvidenceStateEnum.POSITIVE;
	}

	public AssignedRecommendations(
			List<ShortRecomendation> recommendations,
			AssignedRecommendationsEnum type, EvidenceStateEnum evidence_state) {
		this.recommendations = recommendations;
		this.type = type;
		this.evidence_state = evidence_state;
	}

	public AssignedRecommendations(
			List<ShortRecomendation> recommendations, EvidenceStateEnum evidence_state) {
		this.recommendations = recommendations;
		this.type = null;
		this.evidence_state = evidence_state;
	}

	public EvidenceStateEnum getEvidence_state() {
		return evidence_state;
	}

	public void setEvidence_state(EvidenceStateEnum evidence_state) {
		this.evidence_state = evidence_state;
	}

	public AssignedRecommendationsEnum getType() {
		return type;
	}

	public void setType(AssignedRecommendationsEnum type) {
		this.type = type;
	}

	public List<ShortRecomendation> getRecommendations() {
		return recommendations;
	}

	public void setRecommendations(
			List<ShortRecomendation> recommendations) {
		this.recommendations = recommendations;
	}
}
