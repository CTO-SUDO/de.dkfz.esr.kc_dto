package de.dkfz.esr.kc_dto.tumorboard;



import de.dkfz.esr.json_library.GsonClass;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TB_Patients extends GsonClass implements Cloneable {

	private List<TB_Patient> patients;

	public TB_Patients(List<TB_Patient> patients) {
		this.patients = patients;
	}

	public TB_Patients() {
		patients = new ArrayList<>();
	}

	public List<TB_Patient> getPatients() {
		return patients != null ? patients : new ArrayList<>();
	}

	public void setPatients(
			List<TB_Patient> patients) {
		this.patients = patients;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(patients);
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
			TB_Patients s = (TB_Patients) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public TB_Patients clone() throws CloneNotSupportedException {
		TB_Patients clone = (TB_Patients) super.clone();

		if (this.getPatients() != null) {
			List<TB_Patient> patients = new ArrayList<>();
			for (TB_Patient patient : this.getPatients()) {
				patients.add(patient.clone());
			}
			clone.setPatients(patients);
		} else {
			clone.setPatients(null);
		}

		return clone;
	}

}
