package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class WDB_Pathway extends GsonClass implements Serializable {

	private String pathway;
	private List<WDB_PathwayDescription> descriptions;

	public WDB_Pathway(String pathway,
			List<WDB_PathwayDescription> descriptions) {
		this.pathway = pathway;
		this.descriptions = descriptions;
	}

	public WDB_Pathway() {
	}

	@Override
	public int hashCode() {
		int descriptions_hash = descriptions != null ? descriptions.stream().map(Object::hashCode)
				.collect(Collectors.toList()).stream().mapToInt(Integer::intValue).sum() : 0;
		return Objects.hash(pathway, descriptions_hash);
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
			WDB_Pathway s = (WDB_Pathway) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	public String getPathway() {
		return pathway;
	}

	public void setPathway(String pathway) {
		this.pathway = pathway;
	}

	public List<WDB_PathwayDescription> getDescriptions() {
		return descriptions;
	}

	public void setDescriptions(
			List<WDB_PathwayDescription> descriptions) {
		this.descriptions = descriptions;
	}
}
