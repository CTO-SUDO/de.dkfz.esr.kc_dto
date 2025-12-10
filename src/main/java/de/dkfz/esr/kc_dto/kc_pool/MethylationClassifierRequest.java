package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;

public class MethylationClassifierRequest extends GsonClass {

	private String pid;
	private String sample_id;
	private String type;
	private String version;

	public MethylationClassifierRequest() {
	}

	public MethylationClassifierRequest(String pid, String sample_id, String type, String version) {
		this.pid = pid;
		this.sample_id = sample_id;
		this.type = type;
		this.version = version;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
}
