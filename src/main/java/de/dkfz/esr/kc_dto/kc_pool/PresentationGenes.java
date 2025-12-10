package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PresentationGenes extends GsonClass {

	private List<PresentationGene> genes;

	public PresentationGenes() {
		this.genes = new ArrayList<>();
	}

	public PresentationGenes(List<PresentationGene> genes) {
		this.genes = genes;
	}

	public List<PresentationGene> getGenes() {
		genes.sort(null);
		return genes;
	}

	public void setGenes(List<PresentationGene> genes) {
		this.genes = genes;
	}

	@Override
	public int hashCode() {
		return Objects.hash(getGenes());
	}
}
