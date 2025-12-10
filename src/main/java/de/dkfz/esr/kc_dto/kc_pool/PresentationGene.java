package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

public class PresentationGene extends GsonClass implements Cloneable,
		Comparable<PresentationGene> {

	private String gene;
	private String info;

	public PresentationGene(String gene, String sample, String info, String comment,
			Boolean selected) {
		this.gene = gene;
		this.sample = sample;
		this.comment = comment;
		this.selected = selected;
		this.info = info;
	}

	public String getInfo() {
		return info;
	}

	private String sample;
	private String comment;
	private Boolean selected;

	public PresentationGene() {
	}

	public void setInfo(String info) {
		this.info = info;
	}

	public Boolean getSelected() {
		return selected != null ? selected : false;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected != null ? selected : false;
	}

	@Override
	public int compareTo(PresentationGene other) {
		if (!this.getGene().equals(other.getGene())) {
			return this.getGene().compareTo(other.getGene());
		} else {
			return this.getSample().compareTo(other.getSample());
		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(gene, sample);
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
			PresentationGene s = (PresentationGene) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public PresentationGene clone() throws CloneNotSupportedException {
		return (PresentationGene) super.clone();
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}
