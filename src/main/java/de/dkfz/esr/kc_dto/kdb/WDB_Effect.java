package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import java.io.Serializable;
import java.util.Objects;

public class WDB_Effect extends GsonClass implements Serializable, Cloneable,
		Comparable<WDB_Effect> {

	private String type;
	private String effect;

	public WDB_Effect(String type, String effect) {
		this.type = type;
		this.effect = effect;
	}

	private WDB_Effect() {
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getEffect() {
		return effect;
	}

	public void setEffect(String effect) {
		this.effect = effect;
	}

	@Override
	public int hashCode() {
		return Objects.hash(type, effect);
	}

	@Override
	public boolean equals(Object o) {
		if (o == null) {
			return false;
		} else {
			return this.hashCode() == o.hashCode();
		}
	}

	@Override
	public int compareTo(WDB_Effect other) {
		if (this.getEffect() == null && other.getEffect() == null) {
			return 0;
		} else if (this.getEffect() == null && other.getEffect() != null) {
			return -1;
		} else if (this.getEffect() != null && other.getEffect() == null) {
			return 1;
		} else if (this.getEffect() != null && other.getEffect() != null) {
			return this.getEffect().compareTo(other.getEffect());
		} else {
			return -2;
		}
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}
