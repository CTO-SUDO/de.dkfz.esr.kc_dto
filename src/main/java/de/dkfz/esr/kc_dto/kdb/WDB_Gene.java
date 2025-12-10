package de.dkfz.esr.kc_dto.kdb;



import de.dkfz.esr.json_library.GsonClass;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class WDB_Gene extends GsonClass implements Serializable {

	private String gene;
	private List<GeneId> gene_ids;
	private List<WDB_BiomarkerDescription> gene_descriptions;
	private List<WDB_Transcript> transcripts;
	private List<WDB_Pathway> pathways;
	private List<String> types;

	public WDB_Gene() {
	}

	public WDB_Gene(String gene) {
		gene_ids = new ArrayList<>();
		gene_descriptions = new ArrayList<>();
		transcripts = new ArrayList<>();
		pathways = new ArrayList<>();
		this.gene = gene;
		this.types = new ArrayList<>();
	}

	public WDB_Gene(String gene, List<GeneId> gene_ids,
			List<WDB_BiomarkerDescription> gene_descriptions,
			List<WDB_Transcript> transcripts, List<WDB_Pathway> pathways) {
		this.gene = gene;
		this.gene_ids = gene_ids;
		this.gene_descriptions = gene_descriptions;
		this.transcripts = transcripts;
		this.pathways = pathways;
		this.types = new ArrayList<>();
	}

	public WDB_Gene(String gene, List<GeneId> gene_ids,
			List<WDB_BiomarkerDescription> gene_descriptions,
			List<WDB_Transcript> transcripts, List<WDB_Pathway> pathways, List<String> types) {
		this.gene = gene;
		this.gene_ids = gene_ids;
		this.gene_descriptions = gene_descriptions;
		this.transcripts = transcripts;
		this.pathways = pathways;
		this.types = types;
	}

	public List<WDB_BiomarkerDescription> getGene_descriptions() {
		return gene_descriptions;
	}

	public void setGene_descriptions(
			List<WDB_BiomarkerDescription> gene_descriptions) {
		this.gene_descriptions = gene_descriptions;
	}

	public List<String> getTypes() {
		return types;
	}

	public void setTypes(List<String> types) {
		this.types = types;
	}

	public List<GeneId> getGene_ids() {
		return gene_ids;
	}

	public void setGene_ids(List<GeneId> gene_ids) {
		this.gene_ids = gene_ids;
	}

	public List<WDB_Pathway> getPathways() {
		return pathways;
	}

	public void setPathways(List<WDB_Pathway> pathways) {
		this.pathways = pathways;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public List<WDB_Transcript> getTranscripts() {
		return transcripts;
	}

	public void setTranscripts(List<WDB_Transcript> transcripts) {
		this.transcripts = transcripts;
	}
}
