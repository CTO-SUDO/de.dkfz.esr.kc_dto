package de.dkfz.esr.kc_dto.expressionbuilder;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.kdb.WDB_Drug;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class DrugExpressionLevel1 extends GsonClass implements Comparable<DrugExpressionLevel1>,
		Cloneable {

	private List<DrugExpressionLevel2> level2;

	public List<WDB_Drug> getDrugs() {
		return level2.stream().map(DrugExpressionLevel2::getDrugs).flatMap(Collection::stream).collect(
				Collectors.toList());
	}

	public DrugExpressionLevel1() {
		this.level2 = new ArrayList<>();
		addLevel2();
	}

	public List<DrugExpressionLevel2> getLevel2() {
		Collections.sort(level2);
		return level2;
	}

	public void setLevel2(
			List<DrugExpressionLevel2> level2) {
		this.level2 = level2;
	}

	public void addLevel2() {
		DrugExpressionLevel2 newLevel2 = new DrugExpressionLevel2(level2.size());
		level2.add(newLevel2);
	}

	public void addLevel2(DrugExpressionLevel2 newLevel2) {
		level2.add(newLevel2);
	}

	public void removeLevel2(DrugExpressionLevel2 level2ToRemove) {
		int order_nr_to_remove = level2ToRemove.getOrder_nr();
		if (level2.size() > 1 && order_nr_to_remove + 1 != level2.size()) {
			for (DrugExpressionLevel2 de : level2) {
				if (de.getOrder_nr() > order_nr_to_remove) {
					de.setOrder_nr(de.getOrder_nr() - 1);
				}
			}
		}
		level2.remove(level2ToRemove);
		if (level2.isEmpty()) {
			level2.add(new DrugExpressionLevel2(0));
		}
	}

	public String getOutput() {
		StringBuilder outputString = new StringBuilder();
		Collections.sort(level2);
		for (DrugExpressionLevel2 de : level2) {
			if (!de.getOutputString().replace("[", "").replace("]", "")
					.replace("{", "").replace("}", "").replace("AND", "")
					.replace("OR", "")
					.replace("OR_NOT", "")
					.replace("AND_NOT", "").trim().isEmpty()) {
				outputString.append(" ").append(de.getOutputString());
			}
		}
		return outputString.toString().trim();
	}

	public String getOutput_DE() {
		StringBuilder outputString = new StringBuilder();
		Collections.sort(level2);
		for (DrugExpressionLevel2 de : level2) {
			if (!de.getOutputString().replace("[", "").replace("]", "")
					.replace("{", "").replace("}", "").replace("AND", "")
					.replace("OR", "")
					.replace("OR_NOT", "")
					.replace("AND_NOT", "").trim().isEmpty()) {
				outputString.append(" ").append(de.getOutputString());
			}
		}
		return outputString.toString()
				.replace(" AND ", " und ")
				.replace(" OR ", " oder ")
				.replace(" AND_NOT ", " und nicht ")
				.replace(" OR_NOT ", " oder nicht ").trim();
	}

	public void setOutput(String output) {
		//Primefaces Workaround
	}

	@Override
	public int compareTo(DrugExpressionLevel1 other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return 0;
	}

	@Override
	public DrugExpressionLevel1 clone() throws CloneNotSupportedException {
		DrugExpressionLevel1 clone = (DrugExpressionLevel1) super.clone();

		if (this.getLevel2() != null) {
			List<DrugExpressionLevel2> level2s = new ArrayList<>();
			for (DrugExpressionLevel2 level2 : this.getLevel2()) {
				level2s.add(level2.clone());
			}
			clone.setLevel2(level2s);
		} else {
			clone.setLevel2(null);
		}
		return clone;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(level2);
	}
}
