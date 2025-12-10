package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.DrugTypeEnum;
import java.util.Objects;

public class WDB_Drug extends GsonClass implements Comparable<WDB_Drug>, Cloneable {

	private DrugTypeEnum type;
	private String name;

	public WDB_Drug(String name, DrugTypeEnum type) {
		this.type = type;
		this.name = name;
	}

	public WDB_Drug(DrugTypeEnum type, String name) {
		this();
		setType(type);
		setDrug(name);
	}

	private WDB_Drug() {
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDrug() {
		return name;
	}

	public void setDrug(String drug) {
		this.name = drug;
	}

	public String getFullName() {
		return (type != null ? type + ":" : "") + (name != null ? name : "");
	}

	public DrugTypeEnum getType() {
		return type;
	}

	public void setType(DrugTypeEnum type) {
		this.type = type;
	}

	public String getTypeString() {
		return type != null ? type.toString() : "";
	}

	public void setTypeString(String type) {
		this.type = DrugTypeEnum.getEnumByValue(type);
	}

	@Override
	public int compareTo(WDB_Drug other) {
		return other != null && this.getFullName() != null ? this.getFullName()
				.compareTo(other.getFullName()) : 0;
	}

	@Override
	public int hashCode() {
		return Objects.hash(type, name);
	}

	@Override
	public WDB_Drug clone() throws CloneNotSupportedException {
		return (WDB_Drug) super.clone();
	}

	@Override
	public boolean equals(Object o) {
		if (o == null) {
			return false;
		} else {
			return this.hashCode() == o.hashCode();
		}
	}
}
