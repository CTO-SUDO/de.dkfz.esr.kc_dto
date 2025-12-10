package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;

public class MutationEffectResp extends GsonClass {

	private Citations citations;
	private String description;
	private String knownEffect;

	public MutationEffectResp() {
	}

	public MutationEffectResp(Citations citations, String description, String knownEffect) {
		this.citations = citations;
		this.description = description;
		this.knownEffect = knownEffect;
	}

	public Citations getCitations() {
		return citations;
	}

	public void setCitations(Citations citations) {
		this.citations = citations;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getKnownEffect() {
		return knownEffect;
	}

	public void setKnownEffect(String knownEffect) {
		this.knownEffect = knownEffect;
	}
}
