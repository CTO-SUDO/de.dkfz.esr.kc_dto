package de.dkfz.esr.kc_dto.tumorboard;



import de.dkfz.esr.json_library.GsonClass;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Tumorboards extends GsonClass implements Cloneable, Comparable<Tumorboards>,
		Comparator<Tumorboard> {

	private List<Tumorboard> tumorboards;

	public Tumorboards(List<Tumorboard> tumorboards) {
		this.tumorboards = tumorboards;
	}

	public Tumorboards() {
	}

	public List<Tumorboard> getTumorboards() {
		tumorboards.sort(null);
		return tumorboards;
	}

	public void setTumorboards(List<Tumorboard> tumorboards) {
		this.tumorboards = tumorboards;
	}

	@Override
	public int compareTo(Tumorboards o) {
		return 0;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(tumorboards);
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
			Tumorboards s = (Tumorboards) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public Tumorboards clone() throws CloneNotSupportedException {
		Tumorboards clone = (Tumorboards) super.clone();

		List<Tumorboard> boards = new ArrayList<>();
		if (this.getTumorboards() != null) {
			for (Tumorboard board : this.getTumorboards()) {
				boards.add(board.clone());
			}
		} else {
			boards = null;
		}
		clone.setTumorboards(boards);

		return clone;
	}

	@Override
	public int compare(Tumorboard a, Tumorboard b) {
		return b.getDate().compareTo(a.getDate());
	}

}
