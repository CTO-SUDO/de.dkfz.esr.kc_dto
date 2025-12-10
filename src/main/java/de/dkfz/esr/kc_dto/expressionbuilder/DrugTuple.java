package de.dkfz.esr.kc_dto.expressionbuilder;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.DrugTypeEnum;
import de.dkfz.esr.kc_dto.kdb.WDB_Drug;

public class DrugTuple extends GsonClass implements Comparable<DrugTuple>, Cloneable {

	private WDB_Drug x;
	private WDB_Drug y;

	public DrugTuple(WDB_Drug x, WDB_Drug y) {
		this.x = x;
		this.y = y;
	}

	public DrugTuple() {
		this.x = null;
		this.y = null;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((y == null) ? 0 : y.hashCode());
		result = prime * result + ((x == null) ? 0 : x.hashCode());
		return result;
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
			boolean sameX = false;
			boolean sameY = false;
			DrugTuple drugTuple = (DrugTuple) o;
			if ((this.x == null && drugTuple.getX() == null) || (this.x != null && this.x
					.equals(drugTuple.getX()))) {
				sameX = true;
			}
			if ((this.y == null && drugTuple.getY() == null) || (this.y != null && this.y
					.equals(drugTuple.getY()))) {
				sameY = true;
			}
			return sameX && sameY;
		}
		return false;
	}

	@Override
	public int compareTo(DrugTuple other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.x.compareTo(other.x);
	}

	public String getName() {
		String drugclass =
				getX() != null && getX().getName() != null && getX().getType() != null && getX().getType()
						.equals(DrugTypeEnum.DRUG_CLASS) ? getX().getName() :
						(getY() != null && getY().getName() != null && getY().getType() != null
								&& getY().getType().equals(DrugTypeEnum.DRUG_CLASS) ? getY().getName() : "");
		String drug =
				getY() != null && getY().getName() != null && getY().getType() != null && getY().getType()
						.equals(DrugTypeEnum.DRUG) ? getY().getName() :
						(getX() != null && getX().getName() != null && getX().getType() != null
								&& getX().getType().equals(DrugTypeEnum.DRUG) ? getX().getName() : "");
		return drugclass + ":" + drug;
	}

	@Override
	public DrugTuple clone() throws CloneNotSupportedException {
		DrugTuple clone = (DrugTuple) super.clone();
		clone.setX(getX() != null ? getX().clone() : null);
		clone.setY(getY() != null ? getY().clone() : null);
		return clone;
	}

	public WDB_Drug getX() {
		return x;
	}

	public void setX(WDB_Drug x) {
		this.x = x;
	}

	public WDB_Drug getY() {
		return y;
	}

	public void setY(WDB_Drug y) {
		this.y = y;
	}
}
