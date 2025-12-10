package de.dkfz.esr.kc_dto.tumorboard;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

public class TB_Patient extends GsonClass implements Cloneable, Comparable<TB_Patient> {

	private String pid;
	private String applicant;

	public TB_Patient(String pid, String applicant) {
		this.pid = pid;
		this.applicant = applicant;
	}

	public TB_Patient(String pid) {
		this.pid = pid;
	}

	public TB_Patient() {
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getApplicant() {
		return applicant;
	}

	public void setApplicant(String applicant) {
		this.applicant = applicant;
	}

	@Override
	public int compareTo(TB_Patient other) {
		return this.getPid().compareTo(other.getPid());
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(pid, applicant);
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
			TB_Patient s = (TB_Patient) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public TB_Patient clone() throws CloneNotSupportedException {
		return (TB_Patient) super.clone();
	}

}
