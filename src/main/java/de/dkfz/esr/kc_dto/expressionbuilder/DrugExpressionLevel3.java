package de.dkfz.esr.kc_dto.expressionbuilder;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.AndOrEnum;
import de.dkfz.esr.kc_dto.kdb.WDB_Drug;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class DrugExpressionLevel3 extends GsonClass implements Comparable<DrugExpressionLevel3>,
		Cloneable {

	private List<DrugExpression> drugexpression;
	private AndOrEnum and_or;
	private Integer order_nr;

	public List<WDB_Drug> getDrugs() {
		List<WDB_Drug> drugs = drugexpression.stream().map(
				DrugExpression::getDrug).filter(Objects::nonNull).collect(Collectors.toList());
		drugs.addAll(drugexpression.stream().map(
				DrugExpression::getDrugclass).filter(Objects::nonNull).collect(Collectors.toList()));
		return drugs;
	}

	public DrugExpressionLevel3() {
		this.drugexpression = new ArrayList<>();
		drugexpression.add(new DrugExpression());
		this.order_nr = 0;
		this.and_or = AndOrEnum.AND;
	}

	public DrugExpressionLevel3(Integer order_nr) {
		this.drugexpression = new ArrayList<>();
		drugexpression.add(new DrugExpression());
		this.order_nr = order_nr;
		this.and_or = AndOrEnum.AND;
	}

	public void addDrugExpressionBehind(DrugExpression drugExpressionBefore) {
		int ordernumber = drugExpressionBefore.getOrder_nr();
		for (DrugExpression de : drugexpression) {
			if (de.getOrder_nr() > ordernumber) {
				de.setOrder_nr(de.getOrder_nr() + 1);
			}
		}
		drugexpression.add(new DrugExpression(ordernumber + 1, drugExpressionBefore.getAnd_or()));
	}

	public List<DrugExpression> getDrugexpression() {
		Collections.sort(drugexpression);
		return drugexpression;
	}

	public void setDrugexpression(
			List<DrugExpression> drugexpression) {
		this.drugexpression = drugexpression;
	}

	public void addDrugExpression() {
		DrugExpression de = new DrugExpression(drugexpression.size(), AndOrEnum.AND);
		drugexpression.add(de);
	}

	public void addDrugExpression(DrugExpression de) {
		drugexpression.add(de);
	}

	public void removeDrugExpression(DrugExpression drugExpressionToRemove) {
		int order_nr_to_remove = drugExpressionToRemove.getOrder_nr();
		if (drugexpression.size() > 1 && order_nr_to_remove + 1 != drugexpression.size()) {
			for (DrugExpression de : drugexpression) {
				if (de.getOrder_nr() > order_nr_to_remove) {
					de.setOrder_nr(de.getOrder_nr() - 1);
				}
			}
		}
		drugexpression.remove(drugExpressionToRemove);
		if (drugexpression.size() == 0) {
			drugexpression
					.add(new DrugExpression(0, drugExpressionToRemove.getAnd_or()));
		}
	}

	public AndOrEnum getAnd_or() {
		return and_or;
	}

	public void setAnd_or(AndOrEnum and_or) {
		this.and_or = and_or;
	}

	public AndOrEnum getAndOrDrug() {
		return drugexpression.get(0).getAnd_or();
	}

	public void setAndOrDrug(AndOrEnum andor) {
		for (DrugExpression de : drugexpression) {
			de.setAnd_or(andor);
		}
	}

	public Integer getOrder_nr() {
		return order_nr;
	}

	public void setOrder_nr(Integer order_nr) {
		this.order_nr = order_nr;
	}

	@Override
	public int compareTo(DrugExpressionLevel3 other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.order_nr.compareTo(other.order_nr);
	}

	public String getOutputString() {
		StringBuilder outputString = new StringBuilder();
		Collections.sort(drugexpression);
		if (drugexpression.size() <= 1 ||
				(drugexpression.size() == 2 && drugexpression.get(drugexpression.size() - 1)
						.getOutputString().replace("[", "").replace("]", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "").trim().isEmpty())) {
			if (order_nr != 0) {
				outputString.append(and_or.toString());
			}
		} else {
			if (order_nr == 0) {
				outputString.append("[");
			} else {
				outputString.append(and_or.toString()).append(" [");
			}
		}
		for (DrugExpression de : drugexpression) {
			if (!de.getOutputString().replace("[", "").replace("]", "")
					.replace("AND", "").replace("OR", "")
					.replace("AND_NOT", "").replace("OR_NOT", "")
					.trim().isEmpty()) {
				outputString.append(" ").append(de.getOutputString());
			}
		}
		if (drugexpression.size() <= 1 ||
				(drugexpression.size() == 2 && drugexpression.get(drugexpression.size() - 1)
						.getOutputString().replace("[", "").replace("]", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "")
						.trim().isEmpty())) {
			return outputString.toString().replace("[ ", "[");
		} else {
			return outputString.append("]").toString().replace("[ ", "[");
		}
	}

	public String getOutputString_DE() {
		StringBuilder outputString = new StringBuilder();
		Collections.sort(drugexpression);
		if (drugexpression.size() <= 1 ||
				(drugexpression.size() == 2 && drugexpression.get(drugexpression.size() - 1)
						.getOutputString().replace("[", "").replace("]", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "").trim().isEmpty())) {
			if (order_nr != 0) {
				outputString.append(and_or.toString());
			}
		} else {
			if (order_nr == 0) {
				outputString.append("[");
			} else {
				outputString.append(and_or.toString()).append(" [");
			}
		}
		for (DrugExpression de : drugexpression) {
			if (!de.getOutputString().replace("[", "").replace("]", "")
					.replace("AND", "").replace("OR", "")
					.replace("AND_NOT", "").replace("OR_NOT", "")
					.trim().isEmpty()) {
				outputString.append(" ").append(de.getOutputString());
			}
		}
		if (drugexpression.size() <= 1 ||
				(drugexpression.size() == 2 && drugexpression.get(drugexpression.size() - 1)
						.getOutputString().replace("[", "").replace("]", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "")
						.trim().isEmpty())) {
			return outputString.toString().replace("[ ", "[");
		} else {
			return outputString.append("]").toString().replace("[ ", "[")
					.replace(" AND ", " und ")
					.replace(" OR ", " oder ")
					.replace(" AND_NOT ", " und nicht ")
					.replace(" OR_NOT ", " oder nicht ");
		}
	}

	@Override
	protected DrugExpressionLevel3 clone() throws CloneNotSupportedException {
		DrugExpressionLevel3 clone = (DrugExpressionLevel3) super.clone();

		if (this.getDrugexpression() != null) {
			List<DrugExpression> des = new ArrayList<>();
			for (DrugExpression de : this.getDrugexpression()) {
				des.add(de.clone());
			}
			clone.setDrugexpression(des);
		} else {
			clone.setDrugexpression(null);
		}
		return clone;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(and_or, order_nr, drugexpression);
	}
}
