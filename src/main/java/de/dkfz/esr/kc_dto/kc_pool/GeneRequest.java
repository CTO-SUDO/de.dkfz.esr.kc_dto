package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.UUID;

public class GeneRequest extends GsonClass {

	private UUID id;
	private String pid;
	private String sample_id;
	private String gene;
	private String type;
	private String gene_nr;
	private UUID partner_nr;
	private String fusion_nr;

	public GeneRequest() {
	}

	public GeneRequest(String pid, String gene, UUID id, String sample_id, String type,
			String gene_nr,
			UUID partner_nr, String fusion_nr) {
		this.id = id;
		this.pid = pid;
		this.sample_id = sample_id;
		this.gene = gene;
		this.type = type;
		this.gene_nr = gene_nr;
		this.partner_nr = partner_nr;
		this.fusion_nr = fusion_nr;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getSample_id() {
		return sample_id;
	}

	public void setSample_id(String sample_id) {
		this.sample_id = sample_id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getGene_nr() {
		return gene_nr;
	}

	public void setGene_nr(String gene_nr) {
		this.gene_nr = gene_nr;
	}

	public UUID getPartner_nr() {
		return partner_nr;
	}

	public void setPartner_nr(UUID partner_nr) {
		this.partner_nr = partner_nr;
	}

	public String getFusion_nr() {
		return fusion_nr;
	}

	public void setFusion_nr(String fusion_nr) {
		this.fusion_nr = fusion_nr;
	}
}
