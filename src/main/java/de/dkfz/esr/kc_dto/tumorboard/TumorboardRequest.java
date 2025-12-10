package de.dkfz.esr.kc_dto.tumorboard;



import de.dkfz.esr.json_library.GsonClass;
import java.util.UUID;

public class TumorboardRequest extends GsonClass {

	private UUID tumorboard_id;
	private String pidtype;

	public TumorboardRequest() {
	}

	public TumorboardRequest(UUID tumorboard_id, String pidtype) {
		this.tumorboard_id = tumorboard_id;
		this.pidtype = pidtype;
	}

	public TumorboardRequest(UUID tumorboard_id) {
		this.tumorboard_id = tumorboard_id;
	}

	public UUID getTumorboard_id() {
		return tumorboard_id;
	}

	public void setTumorboard_id(UUID tumorboard_id) {
		this.tumorboard_id = tumorboard_id;
	}

	public String getPidtype() {
		return pidtype;
	}

	public void setPidtype(String pidtype) {
		this.pidtype = pidtype;
	}
}
