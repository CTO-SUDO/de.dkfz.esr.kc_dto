package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

public class GeneId extends GsonClass implements Cloneable, Comparable<GeneId> {

	private String gene_id;
	private String gene_type;

	public GeneId() {
	}

	public GeneId(String gene_id, String gene_type) {
		this.gene_id = gene_id;
		this.gene_type = gene_type;
	}

	public String getGene_id() {
		return gene_id;
	}

	public void setGene_id(String gene_id) {
		this.gene_id = gene_id;
	}

	public String getGene_type() {
		return gene_type;
	}

	public void setGene_type(String gene_type) {
		this.gene_type = gene_type;
	}


	@Override
	public int compareTo(GeneId o) {
		return this.getGene_id().compareTo(o.getGene_id());
	}

	@Override
	public int hashCode() {
		return Objects.hash(gene_id, gene_type);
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
			GeneId s = (GeneId) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public GeneId clone() throws CloneNotSupportedException {
		return (GeneId) super.clone();
	}
}

