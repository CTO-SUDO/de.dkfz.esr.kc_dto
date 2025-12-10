package de.dkfz.esr.kc_dto.expressionbuilder;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.AndOrEnum;
import de.dkfz.esr.kc_dto.kdb.WDB_Drug;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class DrugExpressionLevel2 extends GsonClass implements Comparable<DrugExpressionLevel2>,
		Cloneable {

	private List<DrugExpressionLevel3> level3;
	private AndOrEnum and_or;
	private Integer order_nr;

	public List<WDB_Drug> getDrugs() {
		return level3.stream().map(DrugExpressionLevel3::getDrugs).flatMap(Collection::stream)
				.collect(Collectors.toList());
	}


	public DrugExpressionLevel2() {
		this.level3 = new ArrayList<>();
		this.and_or = AndOrEnum.AND;
		this.order_nr = 0;
	}

	public DrugExpressionLevel2(Integer order_nr) {
		this.level3 = new ArrayList<>();
		DrugExpressionLevel3 l3 = new DrugExpressionLevel3();
		level3.add(l3);
		this.order_nr = order_nr;
		this.and_or = AndOrEnum.AND;
	}

	public void addLevel3() {
		DrugExpressionLevel3 newLevel3 = new DrugExpressionLevel3(level3.size());
		level3.add(newLevel3);
	}

	public void addLevel3(DrugExpressionLevel3 newLevel3) {
		level3.add(newLevel3);
	}

	public void removeLevel3(DrugExpressionLevel3 level3ToRemove) {
		int order_nr_to_remove = level3ToRemove.getOrder_nr();
		if (level3.size() > 1 && order_nr_to_remove + 1 != level3.size()) {
			for (DrugExpressionLevel3 de : level3) {
				if (de.getOrder_nr() > order_nr_to_remove) {
					de.setOrder_nr(de.getOrder_nr() - 1);
				}
			}
		}
		level3.remove(level3ToRemove);
		if (level3.isEmpty()) {
			level3.add(new DrugExpressionLevel3(0));
		}
	}

	public List<DrugExpressionLevel3> getLevel3() {
		Collections.sort(level3);
		return level3;
	}

	public void setLevel3(
			List<DrugExpressionLevel3> level3) {
		this.level3 = level3;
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

	@Override
	public int compareTo(DrugExpressionLevel2 other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.order_nr.compareTo(other.order_nr);
	}

	public String getOutputString() {
		StringBuilder outputString = new StringBuilder();
		Collections.sort(level3);
		if (level3.size() <= 1 ||
				(level3.size() == 2 && level3.get(level3.size() - 1).getOutputString().replace("{", "")
						.replace("}", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "")
						.trim().isEmpty())) {
			if (order_nr != 0) {
				outputString.append(and_or.toString());
			}
		} else {
			if (order_nr == 0) {
				outputString.append("{");
			} else {
				outputString.append(and_or.toString()).append(" {");
			}
		}
		for (DrugExpressionLevel3 de : level3) {
			if (!de.getOutputString().replace("{", "").replace("}", "")
					.replace("AND", "").replace("OR", "")
					.replace("AND_NOT", "").replace("OR_NOT", "")
					.trim().isEmpty()) {
				outputString.append(" ").append(de.getOutputString());
			}
		}
		if (level3.size() <= 1 ||
				(level3.size() == 2 && level3.get(level3.size() - 1).getOutputString().replace("{", "")
						.replace("}", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "")
						.trim().isEmpty())) {
			return outputString.toString();
		} else {
			return outputString.append("}").toString();
		}
	}

	public String getOutputString_DE() {
		StringBuilder outputString = new StringBuilder();
		Collections.sort(level3);
		if (level3.size() <= 1 ||
				(level3.size() == 2 && level3.get(level3.size() - 1).getOutputString().replace("{", "")
						.replace("}", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "")
						.trim().isEmpty())) {
			if (order_nr != 0) {
				outputString.append(and_or.toString());
			}
		} else {
			if (order_nr == 0) {
				outputString.append("{");
			} else {
				outputString.append(and_or.toString()).append(" {");
			}
		}
		for (DrugExpressionLevel3 de : level3) {
			if (!de.getOutputString().replace("{", "").replace("}", "")
					.replace("AND", "").replace("OR", "")
					.replace("AND_NOT", "").replace("OR_NOT", "")
					.trim().isEmpty()) {
				outputString.append(" ").append(de.getOutputString());
			}
		}
		if (level3.size() <= 1 ||
				(level3.size() == 2 && level3.get(level3.size() - 1).getOutputString().replace("{", "")
						.replace("}", "")
						.replace("AND", "").replace("OR", "")
						.replace("AND_NOT", "").replace("OR_NOT", "")
						.trim().isEmpty())) {
			return outputString.toString();
		} else {
			return outputString.append("}").toString()
					.replace(" AND ", " und ")
					.replace(" OR ", " oder ")
					.replace(" AND_NOT ", " und nicht ")
					.replace(" OR_NOT ", " oder nicht ")
					;
		}
	}

	@Override
	protected DrugExpressionLevel2 clone() throws CloneNotSupportedException {
		DrugExpressionLevel2 clone = (DrugExpressionLevel2) super.clone();

		if (this.getLevel3() != null) {
			List<DrugExpressionLevel3> level3s = new ArrayList<>();
			for (DrugExpressionLevel3 level3 : this.getLevel3()) {
				level3s.add(level3.clone());
			}
			clone.setLevel3(level3s);
		} else {
			clone.setLevel3(null);
		}
		return clone;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(and_or, order_nr, level3);
	}
}
