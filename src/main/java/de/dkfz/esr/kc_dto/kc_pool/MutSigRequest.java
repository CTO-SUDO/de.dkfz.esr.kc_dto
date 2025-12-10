package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;

public class MutSigRequest extends GsonClass {


	private String pid;
	private String sample_id;
	private String signature;

	public MutSigRequest() {
	}

	public MutSigRequest(String pid, String sample_id, String signature) {
		this.pid = pid;
		this.sample_id = sample_id;
		this.signature = signature;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getSample_id() {
		return sample_id;
	}

	public void setSample_id(String sample_id) {
		this.sample_id = sample_id;
	}

	public String getSignature() {
		return signature;
	}

	public void setSignature(String signature) {
		this.signature = signature;
	}
}
