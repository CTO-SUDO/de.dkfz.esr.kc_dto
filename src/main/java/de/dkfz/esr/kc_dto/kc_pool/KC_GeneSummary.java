package de.dkfz.esr.kc_dto.kc_pool;



import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import de.dkfz.esr.json_library.GsonClass;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

@Deprecated
public class KC_GeneSummary extends GsonClass implements Comparable<KC_GeneSummary> {


	private String pid;
	private List<String> biosample_ids;
	private String gene;
	private List<String> types;
	private List<UUID> ids;
	private List<String> chrom;
	private List<String> variant_on_gene;
	private List<String> variant_on_protein;
	private List<Integer> start_position;
	private List<Integer> end_position;
	private List<Integer> length;
	private List<String> fusion_partner;
	private List<String> pathways;
	private List<String> effects;
	private List<String> drugs;
	private List<String> knowledgebases;
	private List<Transcript> transcripts;
	private BigDecimal score;
	private List<GeneAttributes> attributes_overview;
	private EvidenceLevel evidence_level;

	private List<String> important_gene_types;
	private transient List<KC_GenomicData> gene_data;
	private List<JsonObject> alterations_overview;

	public KC_GeneSummary(String pid, List<String> biosample_ids, String gene, List<String> types,
			List<UUID> ids, List<String> chrom, List<String> variant_on_gene,
			List<String> variant_on_protein, List<Integer> start_position, List<Integer> end_position,
			List<Integer> length, List<String> fusion_partner, List<String> pathways,
			List<String> knowledgebases, List<Transcript> transcripts, BigDecimal score,
			EvidenceLevel evidence_level, List<String> important_gene_types,
			List<JsonObject> alterations_overview) {
		this.pid = pid;
		this.biosample_ids = biosample_ids;
		this.gene = gene;
		this.types = types;
		this.ids = ids;
		this.chrom = chrom;
		this.variant_on_gene = variant_on_gene;
		this.variant_on_protein = variant_on_protein;
		this.start_position = start_position;
		this.end_position = end_position;
		this.length = length;
		this.fusion_partner = fusion_partner;
		this.pathways = pathways;
		this.knowledgebases = knowledgebases;
		this.transcripts = transcripts;
		this.score = score;
		this.evidence_level = evidence_level;
		this.important_gene_types = important_gene_types;
		this.alterations_overview = alterations_overview;
	}

	public KC_GeneSummary(String pid, List<String> biosample_ids, String gene, List<UUID> ids,
			List<String> pathways,
			List<String> effects, List<String> drugs, List<String> knowledgebases,
			List<Transcript> transcripts, BigDecimal score, List<JsonObject> alterations_overview,
			EvidenceLevel evidence_level) {
		this.pid = pid;
		this.biosample_ids = biosample_ids;
		this.gene = gene;
		this.ids = ids;
		this.pathways = pathways;
		this.effects = effects;
		this.drugs = drugs;
		this.knowledgebases = knowledgebases;
		this.transcripts = transcripts;
		this.score = score;
		this.alterations_overview = alterations_overview;
		this.evidence_level = evidence_level;

		if (alterations_overview != null) {
			this.length = alterations_overview.stream()
					.filter(a -> a.get("length") != null)
					.map(a -> a.get("length").getAsInt()).distinct().collect(Collectors.toList());

			this.types = alterations_overview.stream()
					.filter(a -> a.get("type") != null)
					.map(a -> a.get("type").getAsString()).distinct().collect(Collectors.toList());

			this.chrom = new ArrayList<>();
			this.chrom.addAll(alterations_overview.stream()
					.filter(a -> a.get("chromosome") != null)
					.map(a -> a.get("chromosome").getAsString()).distinct().collect(Collectors.toList()));
			this.chrom.addAll(alterations_overview.stream()
					.filter(a -> a.get("chrom") != null)
					.map(a -> a.get("chrom").getAsString()).distinct().collect(Collectors.toList()));

			this.variant_on_gene = alterations_overview.stream()
					.filter(a -> a.get("variant_on_gene") != null)
					.map(a -> a.get("variant_on_gene").getAsString()).distinct().collect(Collectors.toList());

			this.variant_on_protein = alterations_overview.stream()
					.filter(a -> a.get("variant_on_protein") != null)
					.map(a -> a.get("variant_on_protein").getAsString()).distinct()
					.collect(Collectors.toList());

			this.start_position = new ArrayList<>();
			this.start_position.addAll(alterations_overview.stream()
					.filter(a -> a.get("start_position") != null)
					.map(a -> a.get("start_position").getAsInt()).distinct().collect(Collectors.toList()));
			this.start_position.addAll(alterations_overview.stream()
					.filter(a -> a.get("start") != null)
					.map(a -> a.get("start").getAsInt()).distinct().collect(Collectors.toList()));

			this.end_position = new ArrayList<>();
			this.end_position.addAll(alterations_overview.stream()
					.filter(a -> a.get("end_position") != null)
					.map(a -> a.get("end_position").getAsInt()).distinct().collect(Collectors.toList()));
			this.end_position.addAll(alterations_overview.stream()
					.filter(a -> a.get("end") != null)
					.map(a -> a.get("end").getAsInt()).distinct().collect(Collectors.toList()));

			this.fusion_partner = new ArrayList<>();
			if (alterations_overview.stream().anyMatch(a -> a.get("gene_fusion") != null)) {
				List<JsonArray> jjs = alterations_overview.stream()
						.filter(a -> a.get("gene_fusion") != null)
						.map(a -> a.get("gene_fusion").getAsJsonArray()).distinct()
						.collect(Collectors.toList());
				for (JsonArray j : jjs) {
					for (JsonElement jsonElement : j) {
						fusion_partner.add(jsonElement.getAsString());
					}
				}
			}

			this.attributes_overview = new ArrayList<>();
			for (JsonObject map : alterations_overview) {
				this.attributes_overview.add(new GeneAttributes(map));
			}
		}
	}

	public KC_GeneSummary() {
	}

	public List<JsonObject> getAlterationsBySample(List<String> samples) {
		if (samples == null || samples.size() == 0) {
			return alterations_overview;
		} else {
			return alterations_overview.stream()
					.filter(a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString()))
					.collect(
							Collectors.toList());
		}
	}

	public List<String> getImportant_gene_types() {
		return important_gene_types;
	}

	public void setImportant_gene_types(List<String> important_gene_types) {
		this.important_gene_types = important_gene_types;
	}

	public List<String> getSNVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("snv")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("snv")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("exonic_classification") != null ? gd.get("exonic_classification").getAsString()
								.replace("SNV", "").trim() : null;
				String variant_on_protein =
						gd.get("variant_on_protein") != null ? gd.get("variant_on_protein").getAsString()
								: null;
				String annovar_function =
						gd.get("annovar_function") != null ? gd.get("annovar_function").getAsString() : null;
				if (exonic_classification != null && variant_on_protein != null) {
					sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
				} else if (exonic_classification != null) {
					sb.append(exonic_classification);
				} else if (variant_on_protein != null && !variant_on_protein.isEmpty()) {
					sb.append("(p.").append(variant_on_protein).append(")");
				} else {
					sb.append(" - ");
				}
				if (annovar_function != null) {
					sb.append(", ").append(annovar_function);
				}
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return null;
		}
	}

	public List<String> getMNVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("mnv")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("mnv")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("exonic_classification") != null ? gd.get("exonic_classification").getAsString()
								.replace("SNV", "").trim() : null;
				String variant_on_protein =
						gd.get("variant_on_protein") != null ? gd.get("variant_on_protein").getAsString()
								: null;
				String annovar_function =
						gd.get("annovar_function") != null ? gd.get("annovar_function").getAsString() : null;
				if (exonic_classification != null && variant_on_protein != null) {
					sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
				} else if (exonic_classification != null) {
					sb.append(exonic_classification);
				} else if (variant_on_protein != null) {
					sb.append("(p.").append(variant_on_protein).append(")");
				} else {
					sb.append(" - ");
				}
				if (annovar_function != null) {
					sb.append(", ").append(annovar_function);
				}
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return null;
		}
	}

	public List<String> getGermlineSNVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("snv_germline")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("snv_germline"))
					.collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("exonic_classification") != null ? gd.get("exonic_classification").getAsString()
								.replace("SNV", "").trim() : null;
				String variant_on_protein =
						gd.get("variant_on_protein") != null ? gd.get("variant_on_protein").getAsString()
								: null;
				String annovar_function =
						gd.get("annovar_function") != null ? gd.get("annovar_function").getAsString() : null;
				if (exonic_classification != null && variant_on_protein != null) {
					sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
				} else if (exonic_classification != null) {
					sb.append(exonic_classification);
				} else if (variant_on_protein != null) {
					sb.append("(p.").append(variant_on_protein).append(")");
				} else {
					sb.append(" - ");
				}
				if (annovar_function != null) {
					sb.append(", ").append(annovar_function);
				}
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return null;
		}
	}

	public List<String> getIndels(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("indel")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("indel")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("exonic_classification") != null ? gd.get("exonic_classification").getAsString()
								.replace("frameshift", "fs").replace("deletion", "del").replace("insertion", "ins")
								: null;
				String variant_on_protein =
						gd.get("variant_on_protein") != null ? gd.get("variant_on_protein").getAsString()
								: null;
				String annovar_function =
						gd.get("annovar_function") != null ? gd.get("annovar_function").getAsString() : null;
				if (exonic_classification != null && variant_on_protein != null) {
					sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
				} else if (exonic_classification != null) {
					sb.append(exonic_classification);
				} else if (variant_on_protein != null) {
					sb.append("(p.").append(variant_on_protein).append(")");
				} else {
					sb.append(" - ");
				}
				if (annovar_function != null) {
					sb.append(", ").append(annovar_function);
				}
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return null;
		}
	}

	public List<String> getGermlineIndels(List<String> samples) {
		List<String> indels = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("indel_germline")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("indel_germline"))
					.collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("exonic_classification") != null ? gd.get("exonic_classification").getAsString()
								.replace("frameshift", "fs").replace("deletion", "del").replace("insertion", "ins")
								: null;
				String variant_on_protein =
						gd.get("variant_on_protein") != null ? gd.get("variant_on_protein").getAsString()
								: null;
				String annovar_function =
						gd.get("annovar_function") != null ? gd.get("annovar_function").getAsString() : null;
				if (exonic_classification != null && variant_on_protein != null) {
					sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
				} else if (exonic_classification != null) {
					sb.append(exonic_classification);
				} else if (variant_on_protein != null) {
					sb.append("(p.").append(variant_on_protein).append(")");
				} else {
					sb.append(" - ");
				}
				if (annovar_function != null) {
					sb.append(", ").append(annovar_function);
				}
				indels.add(sb.toString());
			}
			return indels;
		} else {
			return null;
		}
	}

	public List<String> getGSMVs(List<String> samples) {
		List<String> gsmvs = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("gsmvs")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("gsmvs")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("variant_classification") != null ? gd.get("variant_classification")
								.getAsString()
								.replace("_", " ")
								.replace("frameshift", "fs").replace("deletion", "del").replace("insertion", "ins")
								: null;
				String variant_on_protein =
						gd.get("variant_on_protein") != null ? gd.get("variant_on_protein").getAsString()
								: null;
				if (exonic_classification != null && variant_on_protein != null) {
					sb.append(exonic_classification).append(" (p.").append(variant_on_protein).append(")");
				} else if (exonic_classification != null) {
					sb.append(exonic_classification);
				} else if (variant_on_protein != null) {
					sb.append("(p.").append(variant_on_protein).append(")");
				} else {
					sb.append(" - ");
				}
				gsmvs.add(sb.toString());
			}
			return gsmvs;
		} else {
			return null;
		}
	}

	public List<String> getCNVs(List<String> samples) {
		List<String> cnvs = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("cnv")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("cnv")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String cnv_type = gd.get("cnv_type") != null ? gd.get("cnv_type").getAsString() : null;
				String tcn = gd.get("tcn") != null ? gd.get("tcn").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP).toString() : null;
				if (cnv_type != null && tcn != null) {
					sb.append(cnv_type).append(" (TCN: ").append(tcn).append(")");
				} else if (cnv_type != null) {
					sb.append(cnv_type);
				} else if (tcn != null) {
					sb.append("(TCN: ").append(tcn).append(")");
				} else {
					sb.append(" - ");
				}
				cnvs.add(sb.toString());
			}
			return cnvs;
		} else {
			return null;
		}
	}

	public List<String> getRNAs(List<String> samples) {
		List<String> rna = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("rna")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("rna")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String rank = gd.get("rpkm_rank") != null ? gd.get("rpkm_rank").getAsString() : null;
				String foldchange = gd.get("fold_change") != null ? gd.get("fold_change").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP).toString() : null;
				String cohort =
						gd.get("reference_cohort") != null ?
								gd.get("reference_cohort").getAsString().replace("FPKM_148", "FPKM")
										.replace("RPKM_148", "RPKM") + ": "
								: "Rank: ";
				if (rank != null && foldchange != null) {
					sb.append(cohort).append(rank).append(", FC: ").append(foldchange);
				} else if (rank != null) {
					sb.append(cohort).append(rank);
				} else if (foldchange != null) {
					sb.append("FC: ").append(foldchange);
				} else {
					sb.append(" - ");
				}
				rna.add(sb.toString());
			}
			return rna;
		} else {
			return null;
		}
	}

	public List<String> getSVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("sv")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("sv")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String gene_1 =
						gd.get("gene_partner") != null ? getGene() + ", " + gd.get("gene_partner").getAsString()
								: getGene();
				String gene_2 = gd.get("gene_fusion") != null ? gd.get("gene_fusion").getAsString() : null;
				String gene_number =
						gd.get("gene_number") != null ? gd.get("gene_number").getAsString() : null;
				if (gene_number != null) {
					if (gene_number.equals("Gene 1")) {
						if (gene_1 != null && !gene_1.isEmpty()) {
							sb.append(gene_1);
						} else {
							sb.append(" - ");
						}
						sb.append(":");
						if (gene_2 != null && !gene_2.isEmpty()) {
							sb.append(gene_2);
						} else {
							sb.append(" - ");
						}
					} else if (gene_number.equals("Gene 2")) {
						if (gene_2 != null && !gene_2.isEmpty()) {
							sb.append(gene_2);
						} else {
							sb.append(" - ");
						}
						sb.append(":");
						if (gene_1 != null && !gene_1.isEmpty()) {
							sb.append(gene_1);
						} else {
							sb.append(" - ");
						}
					}
				} else {
					sb.append(" - ");
				}
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return null;
		}
	}

	public List<String> getFusions(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equals("fusion")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equals("fusion")).collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String gene_1 =
						gd.get("gene_partner") != null ? getGene() + ", " + gd.get("gene_partner").getAsString()
								: getGene();
				String gene_2 = gd.get("gene_fusion") != null ? gd.get("gene_fusion").getAsString() : null;
				String gene_number =
						gd.get("gene_number") != null ? gd.get("gene_number").getAsString() : null;
				String confidence =
						gd.get("confidence") != null ? gd.get("confidence").getAsString() : null;
				String reading_frame =
						gd.get("reading_frame") != null ? gd.get("reading_frame").getAsString() : null;
				if (gene_number != null) {
					if (gene_number.equals("Gene 1")) {
						if (gene_1 != null && !gene_1.isEmpty()) {
							sb.append(gene_1);
						} else {
							sb.append(" - ");
						}
						sb.append(":");
						if (gene_2 != null && !gene_2.isEmpty()) {
							sb.append(gene_2);
						} else {
							sb.append(" - ");
						}
					} else if (gene_number.equals("Gene 2")) {
						if (gene_2 != null && !gene_2.isEmpty()) {
							sb.append(gene_2);
						} else {
							sb.append(" - ");
						}
						sb.append(":");
						if (gene_1 != null && !gene_1.isEmpty()) {
							sb.append(gene_1);
						} else {
							sb.append(" - ");
						}
					}
					if (confidence != null && reading_frame != null) {
						sb.append(" (").append(confidence).append(" confidence").append(", ")
								.append(reading_frame).append(")");
					} else if (confidence != null) {
						sb.append(" (").append(confidence).append(" confidence").append(")");
					} else if (reading_frame != null) {
						sb.append(" (").append(reading_frame).append(")");
					}
				} else {
					if (gene_1 != null && !gene_1.isEmpty()) {
						sb.append(gene_1);
					} else {
						sb.append(" - ");
					}
					sb.append(":");
					if (gene_2 != null && !gene_2.isEmpty()) {
						sb.append(gene_2);
					} else {
						sb.append(" - ");
					}
				}
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return null;
		}
	}

	public List<JsonObject> getAlterations_overview() {
		return alterations_overview;
	}

	public void setAlterations_overview(List<JsonObject> alterations_overview) {
		this.alterations_overview = alterations_overview;
	}

	public List<Transcript> getTranscripts() {
		if (transcripts != null) {
			transcripts.stream().filter(Objects::nonNull).collect(Collectors.toList()).sort(null);
		} else {
			transcripts = new ArrayList<>();
		}
		return transcripts.stream().filter(Objects::nonNull).collect(Collectors.toList());
	}

	public void setTranscripts(List<Transcript> transcripts) {
		this.transcripts = transcripts;
	}

	public Transcript getCanonical_transcript() {
		return getTranscripts() != null && getTranscripts().size() > 0 ? getTranscripts().get(0) : null;
	}

	public List<Integer> getLength() {
		if (length == null) {
			return new ArrayList<>();
		} else {
			length.sort(null);
			return length;
		}
	}

	public void setLength(List<Integer> length) {
		this.length = length;
	}

	public List<GeneAttributes> getAttributes_overview() {
		return attributes_overview;
	}

	public void setAttributes_overview(
			List<GeneAttributes> attributes_overview) {
		this.attributes_overview = attributes_overview;
	}

	public EvidenceLevel getEvidence_level() {
		return evidence_level != null ? evidence_level
				: new EvidenceLevel("", BigDecimal.valueOf(-1000.0F), "", "");
	}

	public void setEvidence_level(EvidenceLevel evidence_level) {
		this.evidence_level = evidence_level;
	}

	public List<Integer> getStart_position() {
		if (start_position == null) {
			return new ArrayList<>();
		} else {
			start_position.sort(null);
			return start_position;
		}
	}

	public void setStart_position(List<Integer> start_position) {
		this.start_position = start_position;
	}

	public List<Integer> getEnd_position() {
		if (end_position == null) {
			return new ArrayList<>();
		} else {
			end_position.sort(null);
			return end_position;
		}
	}

	public void setEnd_position(List<Integer> end_position) {
		this.end_position = end_position;
	}

	public List<String> getFusion_partner() {
		if (fusion_partner == null) {
			return new ArrayList<>();
		} else {
			fusion_partner.sort(null);
			return fusion_partner;
		}
	}

	public void setFusion_partner(List<String> fusion_partner) {
		this.fusion_partner = fusion_partner;
	}

	public String getFusionPartner_String() {
		return StringUtils.join(getFusion_partner(), ", ");
	}

	public List<String> getVariant_on_gene() {
		if (variant_on_gene == null) {
			return new ArrayList<>();
		} else {
			variant_on_gene = variant_on_gene.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_gene.sort(null);
			return variant_on_gene.stream().filter(Objects::nonNull).map(
					a -> a.replace(" (SNV)", "").replace(" (Germline SNV)", "").replace(" (InDel)", "")
							.replace(" (Germline InDel)", "")).collect(Collectors.toList());
		}
	}

	public void setVariant_on_gene(List<String> variant_on_gene) {
		this.variant_on_gene = variant_on_gene;
	}

	public List<String> getVariant_on_gene_SNV() {
		if (variant_on_gene == null) {
			return new ArrayList<>();
		} else {
			variant_on_gene = variant_on_gene.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_gene.sort(null);
			return variant_on_gene.stream().filter(a -> a != null && a.contains(" (SNV)"))
					.map(a -> a.replace(" (SNV)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_gene_gSmVs() {
		if (variant_on_gene == null) {
			return new ArrayList<>();
		} else {
			variant_on_gene = variant_on_gene.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_gene.sort(null);
			return variant_on_gene.stream().filter(a -> a != null && a.contains(" (gSmVs)"))
					.map(a -> a.replace(" (gSmVs)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_gene_Germline_SNV() {
		if (variant_on_gene == null) {
			return new ArrayList<>();
		} else {
			variant_on_gene = variant_on_gene.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_gene.sort(null);
			return variant_on_gene.stream().filter(a -> a != null && a.contains(" (Germline SNV)"))
					.map(a -> a.replace(" (Germline SNV)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_gene_Germline_InDel() {
		if (variant_on_gene == null) {
			return new ArrayList<>();
		} else {
			variant_on_gene = variant_on_gene.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_gene.sort(null);
			return variant_on_gene.stream().filter(a -> a != null && a.contains(" (Germline InDel)"))
					.map(a -> a.replace(" (Germline InDel)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_gene_InDel() {
		if (variant_on_gene == null) {
			return new ArrayList<>();
		} else {
			variant_on_gene = variant_on_gene.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_gene.sort(null);
			return variant_on_gene.stream().filter(a -> a != null && a.contains(" (InDel)"))
					.map(a -> a.replace(" (InDel)", "")).collect(Collectors.toList());
		}
	}

	public String getVariant_on_gene_String() {
		return StringUtils.join(getVariant_on_gene(), ", ");
	}

	public String getVariant_on_gene_SNV_String() {
		return StringUtils.join(getVariant_on_gene_SNV(), ", ");
	}

	public String getVariant_on_gene_gSmVs_String() {
		return StringUtils.join(getVariant_on_gene_gSmVs(), ", ");
	}

	public String getVariant_on_gene_Germline_SNV_String() {
		return StringUtils.join(getVariant_on_gene_Germline_SNV(), ", ");
	}

	public String getVariant_on_gene_Germline_InDel_String() {
		return StringUtils.join(getVariant_on_gene_Germline_InDel(), ", ");
	}

	public String getVariant_on_gene_InDel_String() {
		return StringUtils.join(getVariant_on_gene_InDel(), ", ");
	}

	public List<String> getVariant_on_protein() {
		if (variant_on_protein == null) {
			return new ArrayList<>();
		} else {
			variant_on_protein = variant_on_protein.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_protein.sort(null);
			return variant_on_protein.stream().filter(Objects::nonNull).map(
					a -> a.replace(" (SNV)", "").replace(" (Germline SNV)", "").replace(" (InDel)", "")
							.replace(" (Germline InDel)", "")).collect(Collectors.toList());
		}
	}

	public void setVariant_on_protein(List<String> variant_on_protein) {
		this.variant_on_protein = variant_on_protein;
	}

	public List<String> getVariant_on_protein_SNV() {
		if (variant_on_protein == null) {
			return new ArrayList<>();
		} else {
			variant_on_protein = variant_on_protein.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_protein.sort(null);
			return variant_on_protein.stream().filter(a -> a != null && a.contains(" (SNV)"))
					.map(a -> a.replace(" (SNV)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_protein_Germline_SNV() {
		if (variant_on_protein == null) {
			return new ArrayList<>();
		} else {
			variant_on_protein = variant_on_protein.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_protein.sort(null);
			return variant_on_protein.stream().filter(a -> a != null && a.contains(" (Germline SNV)"))
					.map(a -> a.replace(" (Germline SNV)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_protein_Germline_InDel() {
		if (variant_on_protein == null) {
			return new ArrayList<>();
		} else {
			variant_on_protein = variant_on_protein.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_protein.sort(null);
			return variant_on_protein.stream().filter(a -> a != null && a.contains(" (Germline InDel)"))
					.map(a -> a.replace(" (Germline InDel)", "")).collect(Collectors.toList());
		}
	}

	public List<String> getVariant_on_protein_InDel() {
		if (variant_on_protein == null) {
			return new ArrayList<>();
		} else {
			variant_on_protein = variant_on_protein.stream().filter(Objects::nonNull)
					.collect(Collectors.toList());
			variant_on_protein.sort(null);
			return variant_on_protein.stream().filter(a -> a != null && a.contains(" (InDel)"))
					.map(a -> a.replace(" (InDel)", "")).collect(Collectors.toList());
		}
	}

	public String getVariant_on_protein_SNV_String() {
		return StringUtils.join(getVariant_on_protein_SNV(), ", ");
	}

	public String getVariant_on_protein_Germline_SNV_String() {
		return StringUtils.join(getVariant_on_protein_Germline_SNV(), ", ");
	}

	public String getVariant_on_protein_InDel_String() {
		return StringUtils.join(getVariant_on_protein_InDel(), ", ");
	}

	public String getVariant_on_protein_String_Germline_InDel() {
		return StringUtils.join(getVariant_on_protein_Germline_InDel(), ", ");
	}

	public String getVariant_on_protein_String() {
		return StringUtils.join(getVariant_on_protein(), ", ");
	}

	public List<String> getChrom() {
		if (chrom == null) {
			return new ArrayList<>();
		} else {
			chrom.sort(null);
			return chrom;
		}
	}

	public void setChrom(List<String> chrom) {
		this.chrom = chrom;
	}

	public String getChrom_String() {
		return StringUtils.join(getChrom(), ", ");
	}

	public List<KC_GenomicData> getGene_data() {
		if (gene_data != null) {
			gene_data.sort(null);
		} else {
			gene_data = new ArrayList<>();
		}
		return gene_data;
	}

	public void setGene_data(List<KC_GenomicData> gene_data) {
		this.gene_data = gene_data;
	}

	public List<KC_GenomicData> getGene_dataBySample(List<String> samples) {
		if (samples != null && samples.size() > 0) {
			return getGene_data().stream().filter(a -> samples.contains(a.getBiosample_id()))
					.collect(Collectors.toList());
		} else {
			return getGene_data();
		}
	}

	public List<UUID> getIds() {
		if (ids != null) {
			ids.sort(null);
		} else {
			ids = new ArrayList<>();
		}
		return ids;
	}

	public void setIds(List<UUID> ids) {
		this.ids = ids;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public List<String> getBiosample_ids() {
		if (biosample_ids != null) {
			biosample_ids.sort(null);
		} else {
			biosample_ids = new ArrayList<>();
		}
		return biosample_ids;
	}

	public void setBiosample_ids(List<String> biosample_ids) {
		this.biosample_ids = biosample_ids;
	}

	public List<String> getBiosample_idsFiltered(List<String> samples) {
		if (samples != null && samples.size() > 0) {
			return getBiosample_ids().stream().filter(samples::contains).collect(Collectors.toList());
		} else {
			return getBiosample_ids();
		}
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public List<String> getTypes() {
		if (types != null) {
			types.sort(null);
		} else {
			types = new ArrayList<>();
		}
		return types;
	}

	public void setTypes(List<String> types) {
		this.types = types;
	}

	public List<String> getPathways() {
		if (pathways != null) {
			pathways.sort(null);
		} else {
			pathways = new ArrayList<>();
		}
		return pathways;
	}

	public void setPathways(List<String> pathways) {
		this.pathways = pathways;
	}

	public List<String> getEffects() {
		if (effects != null) {
			effects.sort(null);
		} else {
			effects = new ArrayList<>();
		}
		return effects;
	}

	public void setEffects(List<String> effects) {
		this.effects = effects;
	}

	public List<String> getEffects_Oncogenicity() {
		if (effects != null) {
			effects.sort(null);
		} else {
			effects = new ArrayList<>();
		}
		return effects.stream().filter(a -> a.contains("Oncogenicity: ")).map(
				a -> a.replace("Oncogenicity: ", "").replace("00P- ", "").replace("00C- ", "")
						.split("\\(")[0]).distinct().collect(
				Collectors.toList());
	}

	public List<String> getEffects_Mutation_Effect() {
		if (effects != null) {
			effects.sort(null);
		} else {
			effects = new ArrayList<>();
		}
		return effects.stream().filter(a -> a.contains("Mutation Effect: ")).map(
				a -> a.replace("Mutation Effect: ", "").replace("00P- ", "").replace("00C- ", "")
						.split("\\(")[0]).distinct().collect(
				Collectors.toList());
	}

	public List<String> getDrugs() {
		if (drugs != null) {
			drugs.sort(null);
		} else {
			drugs = new ArrayList<>();
		}
		return drugs;
	}

	public void setDrugs(List<String> drugs) {
		this.drugs = drugs;
	}

	public List<String> getKnowledgebases() {
		if (knowledgebases != null) {
			knowledgebases.sort(null);
		} else {
			knowledgebases = new ArrayList<>();
		}
		return knowledgebases;
	}

	public void setKnowledgebases(List<String> knowledgebases) {
		this.knowledgebases = knowledgebases;
	}

	public String getKnowledgebaseCustom(List<String> custom_databases) {
		StringBuilder customKnowledgeBases = new StringBuilder();
		if (knowledgebases != null && custom_databases.stream()
				.anyMatch(a -> knowledgebases.contains(a))) {
			for (String kb : knowledgebases) {
				if (custom_databases.contains(kb)) {
					if (customKnowledgeBases.length() == 0) {
						customKnowledgeBases = new StringBuilder(kb);
					} else {
						customKnowledgeBases.append(", ").append(kb);
					}
				}
			}
			return customKnowledgeBases.toString();
		} else {
			return null;
		}
	}

	public List<String> getKnowledgebasesWithoutCustom(List<String> custom_databases) {
		if (knowledgebases != null) {
			knowledgebases.sort(null);
		} else {
			knowledgebases = new ArrayList<>();
		}
		return knowledgebases.stream().filter(a -> !custom_databases.contains(a))
				.collect(Collectors.toList());
	}

	public BigDecimal getScore() {
		return score;
	}

	public void setScore(BigDecimal score) {
		this.score = score;
	}

	public float getScoreRounded() {
		return score != null ? score.setScale(2, RoundingMode.HALF_UP).floatValue() : 0.0F;
	}

	public List<String> getExonic_classification() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getExonic_classification() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getExonic_classification)
					.filter(Objects::nonNull).sorted().collect(Collectors.toList());
		}
	}

	public String getExonic_classification_String() {
		return StringUtils.join(getExonic_classification(), ", ");
	}

	public List<String> getSv_type() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getSv_type() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getSv_type)
					.filter(Objects::nonNull).map(a -> a.replace(" (CNV)", "").replace(" (SV)", ""))
					.sorted().collect(Collectors.toList());
		}
	}

	public List<String> getSv_type_CNV() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getSv_type() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getSv_type)
					.filter(a -> a != null && a.contains(" (CNV)")).map(a -> a.replace(" (CNV)", ""))
					.sorted().collect(Collectors.toList());
		}
	}

	public String getSv_type_String() {
		return StringUtils.join(getSv_type(), ", ");
	}

	public String getSv_type_CNV_String() {
		return StringUtils.join(getSv_type_CNV(), ", ");
	}

	public List<String> getSv_type_SV() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getSv_type() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getSv_type)
					.filter(a -> a != null && a.contains(" (SV)")).map(a -> a.replace(" (SV)", ""))
					.sorted().collect(Collectors.toList());
		}
	}

	public String getSv_type_SV_String() {
		return StringUtils.join(getSv_type_SV(), ", ");
	}

	public List<String> getCnv_type() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getCnv_type() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getCnv_type)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getCnv_type_String() {
		return StringUtils.join(getCnv_type(), ", ");
	}

	public List<BigDecimal> getTcn() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getTcn() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getTcn)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getTcn_String() {
		return StringUtils.join(getTcn().stream().map(a -> a.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList()), ", ");
	}

	public List<Integer> getReads() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getReads() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getReads)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getReads_String() {
		return StringUtils.join(getReads(), ", ");
	}

	public List<BigDecimal> getFoldchange() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getFoldchange() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getFoldchange)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getFoldchange_String() {
		return StringUtils.join(
				getFoldchange().stream().map(a -> a.setScale(2, RoundingMode.HALF_UP))
						.collect(Collectors.toList()), ", ");
	}

	public List<Integer> getRank() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getRank() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getRank)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getRank_String() {
		return StringUtils.join(getRank(), ", ");
	}

	public List<BigDecimal> getZscore() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getZscore() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getZscore)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getZscore_String() {
		return StringUtils.join(getZscore().stream().map(a -> a.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList()), ", ");
	}

	public List<BigDecimal> getRpkm() {
		if (attributes_overview == null || attributes_overview.stream()
				.noneMatch(a -> a.getRpkm() != null)) {
			return new ArrayList<>();
		} else {
			return attributes_overview.stream()
					.map(GeneAttributes::getRpkm)
					.filter(Objects::nonNull)
					.sorted().collect(Collectors.toList());
		}
	}

	public String getRpkm_String() {
		return StringUtils.join(getRpkm().stream().map(a -> a.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList()), ", ");
	}

	@Override
	public int compareTo(KC_GeneSummary o) {
		if (getScore() == null || o.getScore() == null) {
			return 0;
		}
		return getScore().compareTo(o.getScore());
	}

}
