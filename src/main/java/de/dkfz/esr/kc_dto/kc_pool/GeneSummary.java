package de.dkfz.esr.kc_dto.kc_pool;

/*-
 * #%L
 * ESR KC DTOs
 * %%
 * Copyright (C) 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.kc_dto.adapter.TranscriptGSONAdapterFactory;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

public class GeneSummary extends GsonClass implements Comparable<GeneSummary> {


	private String pid;
	private List<String> samples;
	private String gene;
	private List<UUID> ids;
	private BigDecimal score;
	private EvidenceLevel evidence_level;
	private List<String> knowledgebases;
	private List<String> important_genes_type;
	private List<JsonObject> alterations_overview;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime entry_date;
	private transient List<GenomicData> gene_data;
	private transient final Type listType = new TypeToken<List<String>>() {
	}.getType();
	public GeneSummary() {
	}

	public GeneSummary(String pid, List<String> samples, String gene, List<UUID> ids,
			BigDecimal score,
			EvidenceLevel evidence_level, List<String> knowledgebases, List<String> important_genes_type,
			List<JsonObject> alterations_overview, LocalDateTime entry_date) {
		this.pid = pid;
		this.samples = samples;
		this.gene = gene;
		this.ids = ids;
		this.score = score;
		this.evidence_level = evidence_level;
		this.knowledgebases = knowledgebases;
		this.important_genes_type = important_genes_type;
		this.alterations_overview = alterations_overview;
		this.entry_date = entry_date;
	}

	public boolean listEqualsIgnoreOrder(List<String> list1, List<String> list2) {
		return list1.stream().map(String::toLowerCase).collect(Collectors.toSet())
				.equals(list2.stream().map(String::toLowerCase).collect(Collectors.toSet()));
	}

	public boolean isTypeContained(List<String> types) {
		return getTypes(getSamples()).stream()
				.anyMatch(a -> types.stream().anyMatch(b -> b.equalsIgnoreCase(a)));
	}

	public boolean isCNVTypesIncluded(List<List<String>> cnv_types) {
		return cnv_types.stream().anyMatch(a -> listEqualsIgnoreOrder(a, getCnv_types(getSamples())));
	}

	public boolean isOverExpressionIncluded(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (foldchange != null && getFoldchange(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(foldchange) >= 0))
				|| (rank != null && getRank(getSamples()).stream().anyMatch(a -> a != null && a <= rank))
				|| (zscore != null && getZscore(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(zscore) > 0));
	}

	public boolean isUnderExpressionIncluded(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (foldchange != null && getFoldchange(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(foldchange) <= 0))
				|| (rank != null && getRank(getSamples()).stream().anyMatch(a -> a != null && a >= rank))				|| (zscore != null && getZscore(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(zscore) < 0));
	}

	public boolean isVeryOverExpressionIncluded(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (foldchange != null && getFoldchange(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(foldchange) >= 0))
				||	(rank != null && getRank(getSamples()).stream().anyMatch(a -> a != null && a <= rank))
				|| (zscore != null && getZscore(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(zscore) > 0));
	}

	public boolean isVeryUnderExpressionIncluded(BigDecimal foldchange, Integer rank, BigDecimal zscore) {
		return (foldchange != null && getFoldchange(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(foldchange) <= 0))
				|| (rank != null && getRank(getSamples()).stream().anyMatch(a -> a != null && a >= rank))
				|| (zscore != null && getZscore(getSamples()).stream()
				.anyMatch(a -> a != null && a.compareTo(zscore) < 0));
	}

	public boolean isOtherExpressionIncluded(BigDecimal min_zscore, BigDecimal max_zscore) {
		return getZscore(getSamples()).isEmpty() || getZscore(getSamples()).stream()
						.anyMatch(a -> a != null && a.compareTo(max_zscore) <= 0
								&& a.compareTo(min_zscore) >= 0);
	}

	public boolean isImportantGeneIncluded(List<String> important_gene_types) {
		return getImportant_genes_type().stream().anyMatch(important_gene_types::contains);
	}

	public boolean isImportantGene(String important_gene_type) {
		return getImportant_genes_type().contains(important_gene_type);
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public List<String> getSamples() {
		if (samples != null) {
			samples.sort(null);
		} else {
			samples = new ArrayList<>();
		}
		return samples;
	}

	public void setSamples(List<String> samples) {
		this.samples = samples;
	}

	public List<String> getSamplesFiltered(List<String> samples) {
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			return getSamples().stream().filter(samples::contains).collect(Collectors.toList());
		} else {
			return getSamples();
		}
	}

	public List<String> getSamplesShortFiltered(List<String> samples) {
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			return getSamples().stream().filter(samples::contains)
					.map(this::getbiosampleIdShort).collect(Collectors.toList());
		} else {
			return getSamples().stream().map(this::getbiosampleIdShort).collect(Collectors.toList());
		}
	}

	private String getbiosampleIdShort(String biosample_id) {
		if (biosample_id != null && biosample_id.contains("-") && biosample_id.split("-").length == 4) {
			return biosample_id.split("-")[2] + "-" + biosample_id.split("-")[3];
		} else {
			return biosample_id;
		}
	}

	public List<String> getTypes(List<String> samples) {
		return getAlterationsBySample(samples).stream().map(a -> a.get("type").getAsString()).distinct()
				.sorted()
				.collect(
						Collectors.toList());
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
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

	public BigDecimal getScore() {
		return score;
	}

	public void setScore(BigDecimal score) {
		this.score = score;
	}

	public EvidenceLevel getEvidence_level() {
		return evidence_level != null ? evidence_level
				: new EvidenceLevel("", BigDecimal.valueOf(-1000.0F), "", "");
	}

	public void setEvidence_level(EvidenceLevel evidence_level) {
		this.evidence_level = evidence_level;
	}

	public List<String> getSv_type(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("sv_type") != null)
				.map(a -> a.get("sv_type").getAsString())
				.sorted().collect(Collectors.toList());
	}

	public List<String> getReferenceGenome(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("ref_genome") != null)
				.map(a -> a.get("ref_genome").getAsString())
				.sorted().collect(Collectors.toList());
	}


	public List<BigDecimal> getTcn(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("tcn") != null)
				.map(a -> a.get("tcn").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP))
				.sorted().collect(Collectors.toList());
	}

	public List<BigDecimal> getTcn_ploidy_ratio(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("tcn_ploidy_ratio") != null)
				.map(a -> a.get("tcn_ploidy_ratio")
						.getAsBigDecimal().setScale(2, RoundingMode.HALF_UP))
				.sorted().collect(Collectors.toList());
	}

	public List<BigDecimal> getZscore(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("z_score") != null)
				.map(a -> a.get("z_score")
						.getAsBigDecimal().setScale(2, RoundingMode.HALF_UP))
				.sorted().collect(Collectors.toList());
	}

	public String getZscore_String(List<String> samples) {
		return StringUtils.join(
				new ArrayList<>(getZscore(samples)), ", ");
	}

	public List<BigDecimal> getExpression(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("expression") != null)
				.map(a -> a.get("expression").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP))
				.sorted().collect(Collectors.toList());
	}

	public String getExpression_String(List<String> samples) {
		return StringUtils.join(
				getExpression(samples).stream().map(a -> a)
						.collect(Collectors.toList()), ", ");
	}

	public List<BigDecimal> getFoldchange(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("fold_change") != null)
				.map(a -> a.get("fold_change").getAsBigDecimal().setScale(2, RoundingMode.HALF_UP))
				.sorted().collect(Collectors.toList());
	}

	public String getFoldchange_String(List<String> samples) {
		return StringUtils.join(
				new ArrayList<>(getFoldchange(samples)), ", ");
	}

	public String getTcn_String(List<String> samples) {
		return StringUtils.join(new ArrayList<>(getTcn(samples)), ", ");
	}

	public List<Integer> getReads(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("reads") != null)
				.map(a -> a.get("reads").getAsInt())
				.sorted().collect(Collectors.toList());
	}

	public List<Integer> getRank(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("rpkm_rank") != null)
				.map(a -> a.get("rpkm_rank").getAsInt())
				.sorted().collect(Collectors.toList());
	}

	public String getRank_String(List<String> samples) {
		return StringUtils.join(getRank(samples), ", ");
	}

	public String getReads_String(List<String> samples) {
		return StringUtils.join(getReads(samples), ", ");
	}

	public String getSv_type_String(List<String> samples) {
		return StringUtils.join(getSv_type(samples), ", ");
	}

	public String getCnv_types_String(List<String> samples) {
		return StringUtils.join(getCnv_types(samples), ", ");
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
			return "";
		}
	}

	public BigDecimal getScoreRounded() {
		return score != null ? score.setScale(2, RoundingMode.HALF_UP) : new BigDecimal("0.00");
	}

	public List<String> getExonic_classification(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("exonic_classification") != null)
				.map(a -> a.get("exonic_classification").getAsString())
				.sorted().collect(Collectors.toList());
	}

	public String getExonic_classification_String(List<String> samples) {
		return StringUtils.join(getExonic_classification(samples), ", ");
	}


	public List<String> getVariant_classification(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("variant_classification") != null)
				.map(a -> a.get("variant_classification").getAsString())
				.sorted().collect(Collectors.toList());
	}

	public String getVariant_classification_String(List<String> samples) {
		return StringUtils.join(getExonic_classification(samples), ", ");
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

	public List<String> getImportant_genes_type() {
		return important_genes_type;
	}

	public void setImportant_genes_type(List<String> important_genes_type) {
		this.important_genes_type = important_genes_type;
	}

	public List<JsonObject> getAlterations_overview() {
		return alterations_overview;
	}

	public void setAlterations_overview(List<JsonObject> alterations_overview) {
		this.alterations_overview = alterations_overview;
	}

	public LocalDateTime getEntry_date() {
		return entry_date;
	}

	public void setEntry_date(LocalDateTime entry_date) {
		this.entry_date = entry_date;
	}

	public List<GenomicData> getGene_data() {
		if (gene_data != null) {
			gene_data.sort(null);
		} else {
			gene_data = new ArrayList<>();
		}
		return gene_data;
	}

	public void setGene_data(List<GenomicData> gene_data) {
		this.gene_data = gene_data;
	}

	public List<GenomicData> getGene_dataBySample(List<String> samples) {
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			return getGene_data().stream().filter(a -> samples.contains(a.getSample()))
					.collect(Collectors.toList());
		} else {
			return getGene_data();
		}
	}

	public List<JsonObject> getAlterationsBySample(List<String> samples) {
		if (alterations_overview != null) {
			if (samples == null || samples.isEmpty()) {
				return alterations_overview;
			} else {
				return alterations_overview.stream()
						.filter(a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString()))
						.collect(
								Collectors.toList());
			}
		} else {
			return new ArrayList<>();
		}
	}

	public List<String> getSNVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("SNV")).collect(Collectors.toList());
		} else {
			assert alterations_overview != null;
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("SNV"))
					.collect(Collectors.toList());
		}
		if (!gds.isEmpty()) {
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
			return new ArrayList<>();
		}
	}

	public List<String> getMNVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("MNV")).collect(Collectors.toList());
		} else {
			assert alterations_overview != null;
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("MNV"))
					.collect(Collectors.toList());
		}
		if (!gds.isEmpty()) {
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
			return new ArrayList<>();
		}
	}
	public boolean isWhiteListingGene(List<String> samples){
			if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			return alterations_overview.stream()
						.anyMatch(
								a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
										&& a.get("confidence") != null &&
										((a.get("type").getAsString().toLowerCase().contains("snv") &&
												a.get("confidence").isJsonPrimitive() && a.get("confidence").getAsJsonPrimitive().isNumber() &&
												a.get("confidence").getAsInt() < 8)
										|| (a.get("type").getAsString().toLowerCase().contains("indel") &&
												a.get("confidence").isJsonPrimitive() && a.get("confidence").getAsJsonPrimitive().isNumber() &&
												a.get("confidence").getAsInt() < 7)));
			} else {
				assert alterations_overview != null;
				return alterations_overview.stream()
						.anyMatch(
								a -> a.get("confidence") != null &&
										((a.get("type").getAsString().toLowerCase().contains("snv") &&
												a.get("confidence").isJsonPrimitive() && a.get("confidence").getAsJsonPrimitive().isNumber() &&
												a.get("confidence").getAsInt() < 8)
												|| (a.get("type").getAsString().toLowerCase().contains("indel") &&
												a.get("confidence").isJsonPrimitive() && a.get("confidence").getAsJsonPrimitive().isNumber() &&
												a.get("confidence").getAsInt() < 7)));
			}
	}

	public List<String> getGermlineSNVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("SNV Germline")).collect(Collectors.toList());
		} else {
			assert alterations_overview != null;
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("SNV Germline"))
					.collect(Collectors.toList());
		}
		if (!gds.isEmpty()) {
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
			return new ArrayList<>();
		}
	}

	public List<String> getGermlineIndels(List<String> samples) {
		List<String> indels = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("Indel Germline")).collect(Collectors.toList());
		} else {
			gds = alterations_overview != null ? alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("Indel Germline"))
					.collect(Collectors.toList()) : new ArrayList<>();
		}
		if (!gds.isEmpty()) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String exonic_classification =
						gd.get("exonic_classification") != null ? gd.get("exonic_classification").getAsString()
								.replace("frameshift", "fs").replace("deletion", "del").replace("insertion", "ins")
								.trim()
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
			return new ArrayList<>();
		}
	}

	public List<String> getIndels(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("Indel")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("Indel"))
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
				genes.add(sb.toString());
			}
			return genes;
		} else {
			return new ArrayList<>();
		}
	}


	public List<String> getGSMVs(List<String> samples) {
		List<String> gsmvs = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("gsmvs")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("gsmvs"))
					.collect(Collectors.toList());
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
			return new ArrayList<>();
		}
	}

	public List<String> getCNVs(List<String> samples) {
		List<String> cnvs = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("CNV")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("CNV"))
					.collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String cnv_type = gd.get("cnv_type") != null ? StringUtils.join(
						getListFromJsonArray(gd.get("cnv_type").getAsJsonArray()), ", ") : null;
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
			return new ArrayList<>();
		}
	}

	public List<String> getRNAs(List<String> samples) {
		List<String> rna = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && !samples.isEmpty()) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("RNA")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("RNA"))
					.collect(Collectors.toList());
		}
		if (!gds.isEmpty()) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				Integer rank = gd.get("rpkm_rank") != null ? gd.get("rpkm_rank").getAsInt() : null;
				String foldchange = gd.get("fold_change") != null ? gd.get("fold_change").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP).toString() : null;
				String zscore = gd.get("z_score") != null ? gd.get("z_score").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP).toString() : null;
				String cohort =
						gd.get("reference_cohort") != null ?
								gd.get("reference_cohort").getAsString().replace("FPKM_148", "FPKM")
										.replace("RPKM_148", "RPKM") + " Rank: "
								: "Rank: ";
				if (rank != null && foldchange != null && zscore != null) {
					sb.append(cohort).append(rank).append(", FC: ").append(foldchange).append(", Z-Score: ").append(zscore);
				} else {
					if (rank != null) {
						sb.append(cohort).append(rank);
					}
					if (foldchange != null && rank != null) {
						sb.append(", FC: ").append(foldchange);
					} else {
						sb.append("FC: ").append(foldchange);
					}
					if(zscore != null && (foldchange != null || rank != null)){
						sb.append(", Z-Score: ").append(zscore);
					}else{
						sb.append("Z-Score: ").append(zscore);
					}
				}
				if (rank == null && foldchange == null && zscore == null)  {
					sb.append(" - ");
				}
				rna.add(sb.toString());
			}
			return rna;
		} else {
			return new ArrayList<>();
		}
	}

	public List<String> getListFromJsonArray(JsonArray ja) {
		return new Gson().fromJson(ja, listType);
	}

	public List<String> getSVs(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("SV")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("SV"))
					.collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String gene_1 =
						gd.get("gene_partner") != null ? getGene() + ", " +
								StringUtils.join(getListFromJsonArray(gd.get("gene_partner").getAsJsonArray()),
										", ")
								: getGene();
				String gene_2 = gd.get("gene_fusion") != null ?
						StringUtils.join(getListFromJsonArray(gd.get("gene_fusion").getAsJsonArray()), ", ")
						: null;
				String gene_number =
						gd.get("gene_number") != null ? gd.get("gene_number").getAsString() : null;
				if (gene_number != null) {
					if (gene_number.equalsIgnoreCase("Gene 1")) {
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
					} else if (gene_number.equalsIgnoreCase("Gene 2")) {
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
			return new ArrayList<>();
		}
	}

	public List<String> getFusions(List<String> samples) {
		List<String> genes = new ArrayList<>();
		List<JsonObject> gds;
		if (alterations_overview != null && samples != null && samples.size() > 0) {
			gds = alterations_overview.stream()
					.filter(
							a -> a.get("sample") != null && samples.contains(a.get("sample").getAsString())
									&& a.get("type").getAsString()
									.equalsIgnoreCase("Fusion")).collect(Collectors.toList());
		} else {
			gds = alterations_overview.stream()
					.filter(a -> a.get("type").getAsString().equalsIgnoreCase("Fusion"))
					.collect(Collectors.toList());
		}
		if (gds.size() > 0) {
			for (JsonObject gd : gds) {
				StringBuilder sb = new StringBuilder();
				String gene_1 =
						gd.get("gene_partner") != null ? getGene() + ", " +
								StringUtils.join(getListFromJsonArray(gd.get("gene_partner").getAsJsonArray()),
										", ")
								: getGene();
				String gene_2 = gd.get("gene_fusion") != null ?
						StringUtils.join(getListFromJsonArray(gd.get("gene_fusion").getAsJsonArray()), ", ")
						: null;
				String gene_number =
						gd.get("gene_number") != null ? gd.get("gene_number").getAsString() : null;
				String confidence =
						gd.get("confidence") != null ? gd.get("confidence").getAsString() : null;
				String reading_frame =
						gd.get("reading_frame") != null ? gd.get("reading_frame").getAsString() : null;
				if (gene_number != null) {
					if (gene_number.equalsIgnoreCase("Gene 1")) {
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
					} else if (gene_number.equalsIgnoreCase("Gene 2")) {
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
			return new ArrayList<>();
		}
	}

	public List<Transcript> getTranscripts(List<String> samples) {
		List<Transcript> transcripts = new ArrayList<>();
		Type type = new TypeToken<List<Transcript>>() {
		}.getType();
		for (JsonObject alt : getAlterationsBySample(samples)) {
			if (alt.get("transcripts") != null) {
				transcripts.addAll(getNewGson().fromJson(alt.get("transcripts").getAsJsonArray(), type));
			}
		}

		return transcripts.stream().sorted().collect(Collectors.toList());
	}

	public Transcript getCanonical_transcript(List<String> samples) {
		return getTranscripts(samples) != null && !getTranscripts(samples).isEmpty() ? getTranscripts(
				samples).get(0) : null;
	}

	public Position getDefaultPosition(List<String> samples) {
		return new Position("", getPositions(samples).stream().map(Position::getStart_position)
				.filter(Objects::nonNull).min(Comparator.comparing(Integer::intValue)).orElse(0),
				getPositions(samples).stream().map(Position::getEnd_position)
						.filter(Objects::nonNull).max(Comparator.comparing(Integer::intValue)).orElse(0),
				"Default");
	}

	public List<Position> getPositions(List<String> samples) {
		List<Position> positions = new ArrayList<>();
		positions.addAll(getAlterationsBySample(samples).stream()
				.filter(a -> a.get("chrom") != null && a.get("position") != null)
				.map(b -> new Position(b.get("chrom").getAsString(),
						b.get("position").getAsInt(),
						b.get("position").getAsInt(),
						b.get("type").getAsString()))
				.collect(Collectors.toList()));
		positions.addAll(getAlterationsBySample(samples).stream()
				.filter(a -> a.get("chrom") != null && a.get("start") != null && a.get("end") != null)
				.map(b -> new Position(b.get("chrom").getAsString(),
						b.get("start").getAsInt(),
						b.get("end").getAsInt(),
						b.get("type").getAsString()))
				.collect(Collectors.toList()));
		positions.addAll(getAlterationsBySample(samples).stream()
				.filter(a -> a.get("chrom_1") != null && a.get("position_1") != null)
				.map(b -> new Position(b.get("chrom_1").getAsString(),
						b.get("position_1").getAsInt(),
						b.get("position_1").getAsInt(),
						b.get("type").getAsString()))
				.collect(Collectors.toList()));
		positions.addAll(getAlterationsBySample(samples).stream()
				.filter(a -> a.get("chrom_2") != null && a.get("position_2") != null)
				.map(b -> new Position(b.get("chrom_2").getAsString(),
						b.get("position_2").getAsInt(),
						b.get("position_2").getAsInt(),
						b.get("type").getAsString()))
				.collect(Collectors.toList()));

		return positions.stream().sorted().collect(Collectors.toList());
	}

	public List<Integer> getEventSizes(List<String> samples) {
		return getPositions(samples).stream().map(Position::getLength).collect(Collectors.toList());
	}

	public List<String> getFusion_partner(List<String> samples) {
		List<String> fusions = new ArrayList<>();
		List<JsonArray> jsonArray =
				getAlterationsBySample(samples).stream()
						.filter(a -> a.get("gene_fusion") != null)
						.map(b -> b.get("gene_fusion").getAsJsonArray())
						.collect(Collectors.toList());
		jsonArray.forEach(s ->
				fusions.addAll(getListFromJsonArray(s)));
		return fusions.stream().distinct().collect(Collectors.toList());
	}

	public List<String> getCnv_types(List<String> samples) {
		List<String> cnv_types = new ArrayList<>();
		List<JsonArray> jsonArray = getAlterationsBySample(samples).stream()
				.filter(a -> a.get("cnv_type") != null)
				.map(a -> a.get("cnv_type").getAsJsonArray())
				.collect(Collectors.toList());
		jsonArray.forEach(s ->
				cnv_types.addAll(getListFromJsonArray(s)));
		return cnv_types.stream().distinct().sorted().collect(Collectors.toList());
	}

	public String getFusionPartner_String(List<String> samples) {
		return StringUtils.join(getFusion_partner(samples), ", ");
	}

	public List<String> getVariant_on_gene(List<String> samples, String type) {
		if (type != null) {
			return getAlterationsBySample(samples).stream()
					.filter(a -> a.get("variant_on_gene") != null && a.get("type").getAsString()
							.equalsIgnoreCase(type))
					.map(b -> b.get("variant_on_gene").getAsString()).sorted().collect(Collectors.toList());
		} else {
			return getAlterationsBySample(samples).stream()
					.filter(a -> a.get("variant_on_gene") != null)
					.map(b -> b.get("variant_on_gene").getAsString()).sorted().collect(Collectors.toList());
		}
	}

	public String getVariant_on_gene_String(List<String> samples, String type) {
		return StringUtils.join(getVariant_on_gene(samples, type), ", ");
	}

	public List<String> getVariant_on_protein(List<String> samples, String type) {
		if (type != null) {
			return getAlterationsBySample(samples).stream()
					.filter(
							a -> a.get("variant_on_protein") != null && a.get("type").getAsString()
									.equalsIgnoreCase(type))
					.map(b -> b.get("variant_on_protein").getAsString()).sorted()
					.collect(Collectors.toList());
		} else {
			return getAlterationsBySample(samples).stream()
					.filter(a -> a.get("variant_on_protein") != null)
					.map(b -> b.get("variant_on_protein").getAsString()).sorted()
					.collect(Collectors.toList());
		}
	}

	public String getVariant_on_protein_String(List<String> samples, String type) {
		return StringUtils.join(getVariant_on_protein(samples, type), ", ");
	}

	public List<BigDecimal> getAlleleFrequencies(List<String> samples) {
		List<BigDecimal> all = new ArrayList<>();
		all.addAll(getTumor_dna_af(samples));
		all.addAll(getTumor_rna_af(samples));
		all.addAll(getAllele_Frequency(samples));
		return all.stream().sorted().collect(Collectors.toList());
	}

	public List<BigDecimal> getTumor_dna_af(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("tumor_dna_af") != null)
				.map(b -> b.get("tumor_dna_af").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList());
	}

	public List<BigDecimal> getTumor_rna_af(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("tumor_rna_af") != null)
				.map(b -> b.get("tumor_rna_af").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList());
	}

	public List<BigDecimal> getAllele_Frequency(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("allele_frequency") != null)
				.map(b -> b.get("allele_frequency").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList());
	}

	public List<BigDecimal> getControl_control_af(List<String> samples) {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("control_control_af") != null)
				.map(b -> b.get("control_control_af").getAsBigDecimal()
						.setScale(2, RoundingMode.HALF_UP))
				.collect(Collectors.toList());
	}

	public List<String> getDbsnp() {
		return getAlterationsBySample(samples).stream()
				.filter(a -> a.get("dbsnp") != null)
				.map(b -> b.get("dbsnp").getAsString())
				.collect(Collectors.toList());
	}

	public String toJSON() {
		Gson gson = getNewGson();
		return gson.toJson(this);
	}

	public Gson getNewGson() {
		return (new GsonBuilder())
				.registerTypeAdapterFactory(new TranscriptGSONAdapterFactory())
				.disableHtmlEscaping().create();
	}

	@Override
	public int compareTo(GeneSummary o) {
		if (getScore() == null || o.getScore() == null) {
			return 0;
		}
		return getScore().equals(o.getScore()) ? getScore().compareTo(o.getScore())
				+ (getGene().compareTo(o.getGene())) / 1000 : getScore().compareTo(o.getScore());
	}
}
