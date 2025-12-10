package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;

public class Biosample extends GsonClass implements Comparable<Biosample> {

	private String biosampleid_humanreadable;
	private String sequencing;
	private Boolean sequenced;

	public Biosample() {
	}

	public Biosample(String biosampleid_humanreadable, Boolean sequenced, String sequencing) {
		this.biosampleid_humanreadable = biosampleid_humanreadable;
		this.sequenced = sequenced;
		this.sequencing = sequencing;
	}

	public String getSequencing() {
		return sequencing;
	}

	public void setSequencing(String sequencing) {
		this.sequencing = sequencing;
	}

	public String getBiosampleid_humanreadable() {
		return biosampleid_humanreadable != null ? biosampleid_humanreadable : "";
	}

	public void setBiosampleid_humanreadable(String biosampleid_humanreadable) {
		this.biosampleid_humanreadable = biosampleid_humanreadable;
	}

	public Boolean getSequenced() {
		return sequenced;
	}

	public void setSequenced(Boolean sequenced) {
		this.sequenced = sequenced;
	}

	@Override
	public int compareTo(Biosample o) {
		return getBiosampleid_humanreadable().compareTo(o.getBiosampleid_humanreadable());
	}
}
