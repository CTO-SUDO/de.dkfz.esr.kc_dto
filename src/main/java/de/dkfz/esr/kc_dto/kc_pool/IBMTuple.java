package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;

public class IBMTuple extends GsonClass implements Comparable<IBMTuple>, Cloneable {

	private Integer index;
	private IntegratedBiomarkerData integratedBiomarkerData;
	private Boolean edited;

	public IBMTuple() {
	}

	public IBMTuple(Integer index, IntegratedBiomarkerData integratedBiomarkerData, Boolean edited) {
		this.index = index;
		this.integratedBiomarkerData = integratedBiomarkerData;
		this.edited = edited;
	}

	public Boolean getEdited() {
		return edited != null ? edited : false;
	}

	public void setEdited(Boolean edited) {
		this.edited = edited;
	}

	public IntegratedBiomarkerData getIntegratedBiomarkerData() {
		return integratedBiomarkerData;
	}

	public void setIntegratedBiomarkerData(
			IntegratedBiomarkerData integratedBiomarkerData) {
		this.integratedBiomarkerData = integratedBiomarkerData;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((index == null) ? 0 : integratedBiomarkerData.hashCode());
		result = prime * result + ((index == null) ? 0 : integratedBiomarkerData.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		} else {
			return this.hashCode() == o.hashCode();
		}
	}

	@Override
	public int compareTo(IBMTuple other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.index.compareTo(other.index);
	}

	@Override
	public IBMTuple clone() throws CloneNotSupportedException {
		IBMTuple tuple = (IBMTuple) super.clone();
		if (getIntegratedBiomarkerData() != null) {
			tuple.setIntegratedBiomarkerData(
					(IntegratedBiomarkerData) getIntegratedBiomarkerData().clone());
		} else {
			tuple.setIntegratedBiomarkerData(null);
		}
		return tuple;
	}

}
