package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;

public class Transcript extends GsonClass implements Comparable<Transcript> {

	private String rank;
	private String gene;
	private String transcript;
	private String transcript_version;
	private String exon;
	private String variant_on_gene;
	private String variant_on_protein;
	private String tsl;
	private String bp_length;

	private String biotype;
	private String unique;

	public Transcript() {
	}

	public Transcript(String rank, String gene, String transcript, String transcript_version,
			String exon, String variant_on_gene, String variant_on_protein, String tsl, String bp_length,
			String unique) {
		this.rank = rank;
		this.gene = gene;
		this.transcript = transcript;
		this.transcript_version = transcript_version;
		this.exon = exon;
		this.variant_on_gene = variant_on_gene;
		this.variant_on_protein = variant_on_protein;
		this.tsl = tsl;
		this.bp_length = bp_length;
		this.unique = unique;
	}

	public String getBiotype() {
		return biotype;
	}

	public void setBiotype(String biotype) {
		this.biotype = biotype;
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(rank, gene, transcript, transcript_version, exon,
						variant_on_gene, variant_on_protein,
						tsl, bp_length, biotype,
						unique
				);
	}

	public Boolean isUnique() {
		return unique != null ? Boolean.valueOf(unique) : null;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getTranscript() {
		return transcript;
	}

	public void setTranscript(String transcript) {
		this.transcript = transcript;
	}

	public String getTranscript_version() {
		return transcript_version;
	}

	public void setTranscript_version(String transcript_version) {
		this.transcript_version = transcript_version;
	}

	public String getExon() {
		return exon;
	}

	public void setExon(String exon) {
		this.exon = exon;
	}

	public String getVariant_on_gene() {
		return variant_on_gene;
	}

	public void setVariant_on_gene(String variant_on_gene) {
		this.variant_on_gene = variant_on_gene;
	}

	public String getVariant_on_protein() {
		return variant_on_protein;
	}

	public void setVariant_on_protein(String variant_on_protein) {
		this.variant_on_protein = variant_on_protein;
	}

	public String getTsl() {
		return tsl;
	}

	public void setTsl(String tsl) {
		this.tsl = tsl;
	}

	public String getBp_length() {
		return bp_length;
	}

	public void setBp_length(String bp_length) {
		this.bp_length = bp_length;
	}

	public String getUnique() {
		return unique;
	}

	public void setUnique(String unique) {
		this.unique = unique;
	}

	@Override
	public int compareTo(Transcript o) {
		return Integer.compare(Integer.parseInt(getRank()), Integer.parseInt(o.getRank()));
	}
}
