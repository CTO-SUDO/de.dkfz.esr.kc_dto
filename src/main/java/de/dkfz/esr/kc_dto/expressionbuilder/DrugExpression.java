package de.dkfz.esr.kc_dto.expressionbuilder;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.AndOrEnum;
import de.dkfz.esr.kc_dto.enums.DrugTypeEnum;
import de.dkfz.esr.kc_dto.kdb.WDB_Drug;
import java.util.Objects;

public class DrugExpression extends GsonClass implements Comparable<DrugExpression>, Cloneable {

	private WDB_Drug drug;
	private WDB_Drug drugclass;
	private WDB_Drug freetext;
	private AndOrEnum and_or;
	private Integer order_nr;
	private Boolean drugOrFreetext;

	public DrugExpression() {
		this.order_nr = 0;
		this.and_or = AndOrEnum.AND;
		this.drugOrFreetext = false;
		this.freetext = new WDB_Drug(DrugTypeEnum.FREE_TEXT, "");
		this.drug = new WDB_Drug(DrugTypeEnum.DRUG, "");
		this.drugclass = new WDB_Drug(DrugTypeEnum.DRUG_CLASS, "");
	}

	public DrugExpression(Integer order_nr, AndOrEnum andor) {
		this.order_nr = order_nr;
		this.and_or = andor;
		this.drugOrFreetext = false;
		this.drug = new WDB_Drug(DrugTypeEnum.DRUG, "");
		this.drugclass = new WDB_Drug(DrugTypeEnum.DRUG_CLASS, "");
		this.freetext = new WDB_Drug(DrugTypeEnum.FREE_TEXT, "");
	}

	public WDB_Drug getDrug() {
		return drug;
	}

	public void setDrug(WDB_Drug drug) {
		this.drug = drug;
	}

	public WDB_Drug getDrugclass() {
		return drugclass;
	}

	public void setDrugclass(WDB_Drug drugclass) {
		this.drugclass = drugclass;
	}

	public WDB_Drug getFreetext() {
		return freetext;
	}

	public void setFreetext(WDB_Drug freetext) {
		this.freetext = freetext;
	}

	public String getFreetextString() {
		return freetext != null ? freetext.getDrug() : "";
	}

	public void setFreetextString(String freetext) {
		if (this.freetext == null) {
			this.freetext = new WDB_Drug(DrugTypeEnum.FREE_TEXT, freetext);
		} else {
			this.freetext.setDrug(freetext);
		}
	}

	public Boolean getDrugOrFreetext() {
		return drugOrFreetext;
	}

	public void setDrugOrFreetext(Boolean drugOrFreetext) {
		this.drugOrFreetext = drugOrFreetext;
	}

	public AndOrEnum getAnd_or() {
		return and_or;
	}

	public void setAnd_or(AndOrEnum and_or) {
		this.and_or = and_or;
	}

	public Integer getOrder_nr() {
		return order_nr;
	}

	public void setOrder_nr(Integer order_nr) {
		this.order_nr = order_nr;
	}

	public void changeDrugOrFreetext() {
		drugOrFreetext = !drugOrFreetext;
	}

	public DrugTuple getDrugclassWithDrugTuple() {
		return new DrugTuple(drugclass, drug);
	}

	public void setDrugclassWithDrugTuple(DrugTuple drugclasswithdrug) {
		this.drugclass =
				drugclasswithdrug != null && drugclasswithdrug.getX() != null ? drugclasswithdrug.getX()
						: new WDB_Drug(DrugTypeEnum.DRUG_CLASS, "");
		this.drug =
				drugclasswithdrug != null && drugclasswithdrug.getY() != null ? drugclasswithdrug.getY()
						: new WDB_Drug(DrugTypeEnum.DRUG, "");
	}

	@Override
	public int compareTo(DrugExpression other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.order_nr.compareTo(other.order_nr);
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(drug, drugclass, freetext, and_or, order_nr, drugOrFreetext);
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
			DrugExpression s = (DrugExpression) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public DrugExpression clone() throws CloneNotSupportedException {
		DrugExpression clone = (DrugExpression) super.clone();

		clone.setDrug(getDrug() != null ? getDrug().clone() : null);
		clone.setDrugclass(getDrugclass() != null ? getDrugclass().clone() : null);
		clone.setFreetext(getFreetext() != null ? getFreetext().clone() : null);

		return clone;
	}

	public String getOutputString() {
		String output = "";
		if (order_nr != 0) {
			output = output + " " + and_or.toString() + " ";
		}
		if (drugOrFreetext) {
			if (freetext != null) {
				output = output + freetext.getDrug();
			}
		} else {
			if (this.drugclass != null && this.drugclass.getDrug() != null && !this.drugclass.getDrug()
					.isEmpty()) {
				output = output + this.drugclass.getDrug();
			}
			if (this.drugclass != null && this.drugclass.getDrug() != null && !this.drugclass.getDrug()
					.isEmpty() && this.drug != null
					&& this.drug.getDrug() != null && !this.drug.getDrug().isEmpty()) {
				output = output + ":";
			}
			if (this.drug != null && this.drug.getDrug() != null && !this.drug.getDrug().isEmpty()) {
				output = output + this.drug.getDrug();
			}
		}
		return output;
	}

	public String getOutputString_DE() {
		String output = "";
		if (order_nr != 0) {
			output = output + " " + and_or.toString() + " ";
		}
		if (drugOrFreetext) {
			if (freetext != null) {
				output = output + freetext.getDrug();
			}
		} else {
			if (this.drugclass != null && this.drugclass.getDrug() != null && !this.drugclass.getDrug()
					.isEmpty()) {
				output = output + this.drugclass.getDrug();
			}
			if (this.drugclass != null && this.drugclass.getDrug() != null && !this.drugclass.getDrug()
					.isEmpty() && this.drug != null
					&& this.drug.getDrug() != null && !this.drug.getDrug().isEmpty()) {
				output = output + ":";
			}
			if (this.drug != null && this.drug.getDrug() != null && !this.drug.getDrug().isEmpty()) {
				output = output + this.drug.getDrug();
			}
		}
		return output
				.replace(" AND ", " und ")
				.replace(" OR ", " oder ")
				.replace(" AND_NOT ", " und nicht ")
				.replace(" OR_NOT ", " oder nicht ");
	}
}
