package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.comparator.IntegratedBiomarkerDataNameComparator;
import de.dkfz.esr.kc_dto.enums.IBMTypeEnum;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class IBMs extends
		GsonClass implements Cloneable, Comparable<IBMs> {

	private String pid;
	private String biosample_id;
	private List<IntegratedBiomarkerData> purity;
	private List<IntegratedBiomarkerData> ploidy;
	private List<IntegratedBiomarkerData> entity;

	private List<IntegratedBiomarkerData> quality;
	private List<IntegratedBiomarkerData> mutational_load;
	private List<IntegratedBiomarkerData> hrd_lst_tai;
	private List<IntegratedBiomarkerData> msi;
	private List<IntegratedBiomarkerData> basket;
	private List<IntegratedBiomarkerData> top_art;
	private List<IntegratedBiomarkerData> altscore;
	private List<IntegratedBiomarkerData> mutational_signature;
	private List<IntegratedBiomarkerData> mutational_signatures;
	private List<IntegratedBiomarkerData> additional_information;
	private List<IntegratedBiomarkerData> methylation_score;
	private Boolean cnv_plot;
	private transient boolean edited;
	private transient IntegratedBiomarkerData selectedBiomarker;

	public IntegratedBiomarkerData getSelectedBiomarker() {
		return selectedBiomarker;
	}

	public void setSelectedBiomarker(IntegratedBiomarkerData selectedBiomarker) {
		this.selectedBiomarker = selectedBiomarker;
	}

	public IBMs() {
		this.purity = new ArrayList<>();
		this.ploidy = new ArrayList<>();
		this.entity = new ArrayList<>();
		this.methylation_score = new ArrayList<>();
		this.quality = new ArrayList<>();
		this.mutational_load = new ArrayList<>();
		this.hrd_lst_tai = new ArrayList<>();
		this.msi = new ArrayList<>();
		this.basket = new ArrayList<>();
		this.top_art = new ArrayList<>();
		this.altscore = new ArrayList<>();
		this.mutational_signature = new ArrayList<>();
		this.mutational_signatures = new ArrayList<>();
		this.additional_information = new ArrayList<>();
		this.pid = "";
		this.biosample_id = "";
		this.cnv_plot = false;
		this.edited = false;
	}

	public IBMs(String pid, String biosample_id) {
		this.purity = new ArrayList<>();
		this.ploidy = new ArrayList<>();
		this.entity = new ArrayList<>();
		this.quality = new ArrayList<>();
		this.mutational_load = new ArrayList<>();
		this.hrd_lst_tai = new ArrayList<>();
		this.msi = new ArrayList<>();
		this.basket = new ArrayList<>();
		this.top_art = new ArrayList<>();
		this.altscore = new ArrayList<>();
		this.mutational_signature = new ArrayList<>();
		this.mutational_signatures = new ArrayList<>();
		this.additional_information = new ArrayList<>();
		this.pid = pid;
		this.biosample_id = biosample_id;
		this.cnv_plot = false;
		this.edited = false;
		this.methylation_score = new ArrayList<>();
	}

	public IBMs(String pid, String biosample_id, List<IntegratedBiomarkerData> purity,
			List<IntegratedBiomarkerData> ploidy,
			List<IntegratedBiomarkerData> entity,
			List<IntegratedBiomarkerData> quality,
			List<IntegratedBiomarkerData> mutational_load,
			List<IntegratedBiomarkerData> hrd_lst_tai,
			List<IntegratedBiomarkerData> msi,
			List<IntegratedBiomarkerData> basket,
			List<IntegratedBiomarkerData> top_art,
			List<IntegratedBiomarkerData> altscore,
			List<IntegratedBiomarkerData> mutational_signature,
			List<IntegratedBiomarkerData> mutational_signatures,
			List<IntegratedBiomarkerData> additional_information,
			List<IntegratedBiomarkerData> methylation_score,
			List<IntegratedBiomarkerData> pancancer_methylation_score, Boolean cnv_plot) {
		this.purity = purity;
		this.ploidy = ploidy;
		this.entity = entity;
		this.quality = quality;
		this.mutational_load = mutational_load;
		this.hrd_lst_tai = hrd_lst_tai;
		this.msi = msi;
		this.basket = basket;
		this.top_art = top_art;
		this.altscore = altscore;
		this.mutational_signature = mutational_signature;
		this.mutational_signatures = mutational_signatures;
		this.additional_information = additional_information;
		this.pid = pid;
		this.biosample_id = biosample_id;
		this.methylation_score = methylation_score;
		this.cnv_plot = cnv_plot;
		this.edited = false;
	}

	public List<IntegratedBiomarkerData> getMethylation_score() {
		if (methylation_score != null) {
			methylation_score.sort(null);
			return methylation_score;
		} else {
			return new ArrayList<>();
		}
	}

	public void setMethylation_score(
			List<IntegratedBiomarkerData> methylation_score) {
		this.methylation_score = methylation_score;
	}

	public List<IntegratedBiomarkerData> getAdditional_information() {
		if (additional_information != null) {
			additional_information.sort(null);
			return additional_information;
		} else {
			return new ArrayList<>();
		}
	}

	public void setAdditional_information(
			List<IntegratedBiomarkerData> additional_information) {
		this.additional_information = additional_information;
	}

	public boolean isEdited() {
		return edited;
	}

	public void setEdited(boolean edited) {
		this.edited = edited;
	}

	public Boolean getCnv_plot() {
		return cnv_plot != null ? cnv_plot : false;
	}

	public void setCnv_plot(Boolean cnv_plot) {
		this.cnv_plot = cnv_plot;
	}

	public List<IBMTuple> getAllEntries() {
		List<IBMTuple> entries = new ArrayList<>();
		int index = 0;
		entries.addAll(getBiomarkerEntries(index));
		entries.addAll(getScoreEntries(entries.size()));
		entries.addAll(getQualityEntries(entries.size()));
		entries.addAll(getMTBInformationEntries(entries.size()));
		return entries;
	}

	public List<IBMTuple> getBiomarkerEntries() {
		int index = 0;
		return getBiomarkerEntries(index);
	}

	public List<IBMTuple> getBiomarkerEntries(int index) {
		List<IBMTuple> entries = new ArrayList<>();

		if (getPloidy() != null && getPloidy().size() > 0) {
			entries.add(
					new IBMTuple(index, getNewestPloidy(), getPloidy() != null && getPloidy().size() > 1));
			index++;
		}
		if (getMutational_load() != null && getMutational_load().size() > 0) {
			entries.add(new IBMTuple(index, getNewestMutational_load(),
					getMutational_load() != null && getMutational_load().size() > 1));
			index++;
		}
		if (getHrd_lst_tai() != null && getHrd_lst_tai().size() > 0) {
			entries.add(new IBMTuple(index, getNewestHrd_lst_tai(),
					getHrd_lst_tai() != null && getHrd_lst_tai().size() > 1));
			index++;
		}
		if (getMutational_signatures() != null && getMutational_signatures().size() > 0) {
			entries.add(new IBMTuple(index, getNewestMutational_signatures(),
					getMutational_signatures() != null && getMutational_signatures().size() > 1));
			index++;
			getMutational_signature().sort(new IntegratedBiomarkerDataNameComparator());
			for (IntegratedBiomarkerData ibd : getMutational_signature()) {
				entries.add(new IBMTuple(index, ibd, false));
				index++;
			}
		}
		if (getMsi() != null && getMsi().size() > 0) {
			entries.add(new IBMTuple(index, getNewestMsi(), getMsi() != null && getMsi().size() > 1));
			index++;
		}
		if (getAltscore() != null && getAltscore().size() > 0) {
			entries.add(new IBMTuple(index, getNewestAltscore(),
					getAltscore() != null && getAltscore().size() > 1));
			index++;
		}
		if (getMethylation_score() != null && getMethylation_score().size() > 0) {
			for (IntegratedBiomarkerData ibmd : getMethylation_score()) {
				entries.add(new IBMTuple(index, ibmd, false));
				index++;
			}
		}
		return entries;
	}


	public List<IBMTuple> getScoreEntries() {
		int index = 0;
		return getScoreEntries(index);
	}

	public List<IBMTuple> getScoreEntries(int index) {
		List<IBMTuple> entries = new ArrayList<>();
		if (getTop_art() != null && getTop_art().size() > 0) {
			entries.add(
					new IBMTuple(index, getNewestTop_art(), getTop_art() != null && getTop_art().size() > 1));
		}
		return entries;
	}

	public List<IBMTuple> getQualityEntries() {
		int index = 0;
		return getQualityEntries(index);
	}

	public List<IBMTuple> getQualityEntries(int index) {
		List<IBMTuple> entries = new ArrayList<>();
		if (getPurity() != null && getPurity().size() > 0) {
			entries.add(
					new IBMTuple(index, getNewestPurity(), getPurity() != null && getPurity().size() > 1));
			index++;
		}
		if (getQuality() != null && getQuality().size() > 0) {
			entries.add(
					new IBMTuple(index, getNewestQuality(), getQuality() != null && getQuality().size() > 1));
		}
		return entries;
	}

	public List<IBMTuple> getMTBInformationEntries() {
		int index = 0;
		return getMTBInformationEntries(index);
	}

	public List<IBMTuple> getMTBInformationEntries(int index) {
		List<IBMTuple> entries = new ArrayList<>();
		if (getEntity() != null && getEntity().size() > 0) {
			entries.add(
					new IBMTuple(index, getNewestEntity(), getEntity() != null && getEntity().size() > 1));
			index++;
		}
		if (getBasket() != null && getBasket().size() > 0) {
			entries.add(
					new IBMTuple(index, getNewestBasket(), getBasket() != null && getBasket().size() > 1));
			index++;
		}
		if (cnv_plot) {
			entries.add(new IBMTuple(index, new IntegratedBiomarkerData(null, null, biosample_id,
					IBMTypeEnum.CNV, "CNV Plot", new ArrayList<>(), LocalDateTime.now(),
					"System", "", pid, false), false));
			index++;
		}
		if (getAdditional_information() != null && getAdditional_information().size() > 0) {
			entries.add(new IBMTuple(index, getNewestAdditionalInformation(),
					getAdditional_information() != null && getAdditional_information().size() > 1));
		}
		return entries;
	}


	public String getBiosample_id() {
		return biosample_id;
	}

	public void setBiosample_id(String biosample_id) {
		this.biosample_id = biosample_id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		IBMs clone = (IBMs) super.clone();

		ArrayList<IntegratedBiomarkerData> purities = new ArrayList<>();
		for (IntegratedBiomarkerData purity : getPurity()) {
			purities.add((IntegratedBiomarkerData) purity.clone());
		}
		clone.setPurity(purities);

		ArrayList<IntegratedBiomarkerData> ploidies = new ArrayList<>();
		for (IntegratedBiomarkerData ploidy : getPloidy()) {
			ploidies.add((IntegratedBiomarkerData) ploidy.clone());
		}
		clone.setPloidy(ploidies);

		ArrayList<IntegratedBiomarkerData> entities = new ArrayList<>();
		for (IntegratedBiomarkerData entity : getEntity()) {
			entities.add((IntegratedBiomarkerData) entity.clone());
		}
		clone.setEntity(entities);

		ArrayList<IntegratedBiomarkerData> qualities = new ArrayList<>();
		for (IntegratedBiomarkerData quality : getQuality()) {
			qualities.add((IntegratedBiomarkerData) quality.clone());
		}
		clone.setQuality(qualities);

		ArrayList<IntegratedBiomarkerData> mutational_loads = new ArrayList<>();
		for (IntegratedBiomarkerData mutational_load : getMutational_load()) {
			mutational_loads.add((IntegratedBiomarkerData) mutational_load.clone());
		}
		clone.setMutational_load(mutational_loads);

		ArrayList<IntegratedBiomarkerData> hrd_lst_tais = new ArrayList<>();
		for (IntegratedBiomarkerData hrd_lst_tai : getHrd_lst_tai()) {
			hrd_lst_tais.add((IntegratedBiomarkerData) hrd_lst_tai.clone());
		}
		clone.setHrd_lst_tai(hrd_lst_tais);

		ArrayList<IntegratedBiomarkerData> msis = new ArrayList<>();
		for (IntegratedBiomarkerData msi : getMsi()) {
			msis.add((IntegratedBiomarkerData) msi.clone());
		}
		clone.setMsi(msis);

		ArrayList<IntegratedBiomarkerData> baskets = new ArrayList<>();
		for (IntegratedBiomarkerData basket : getBasket()) {
			baskets.add((IntegratedBiomarkerData) basket.clone());
		}
		clone.setBasket(baskets);

		ArrayList<IntegratedBiomarkerData> top_arts = new ArrayList<>();
		for (IntegratedBiomarkerData top_art : getTop_art()) {
			top_arts.add((IntegratedBiomarkerData) top_art.clone());
		}
		clone.setTop_art(top_arts);

		ArrayList<IntegratedBiomarkerData> altscores = new ArrayList<>();
		for (IntegratedBiomarkerData altscore : getAltscore()) {
			altscores.add((IntegratedBiomarkerData) altscore.clone());
		}
		clone.setAltscore(altscores);

		ArrayList<IntegratedBiomarkerData> mss = new ArrayList<>();
		for (IntegratedBiomarkerData ms : getMutational_signature()) {
			mss.add((IntegratedBiomarkerData) ms.clone());
		}
		clone.setMutational_signature(mss);

		ArrayList<IntegratedBiomarkerData> mutsigs = new ArrayList<>();
		for (IntegratedBiomarkerData mutsig : getMutational_signatures()) {
			mutsigs.add((IntegratedBiomarkerData) mutsig.clone());
		}
		clone.setMutational_signatures(mutsigs);

		ArrayList<IntegratedBiomarkerData> additional_informations = new ArrayList<>();
		for (IntegratedBiomarkerData additional_information : getAdditional_information()) {
			additional_informations.add((IntegratedBiomarkerData) additional_information.clone());
		}
		clone.setAdditional_information(additional_informations);

		ArrayList<IntegratedBiomarkerData> sarcoma_methylation_scores = new ArrayList<>();
		for (IntegratedBiomarkerData sarcoma_methylation_score : getMethylation_score()) {
			sarcoma_methylation_scores.add((IntegratedBiomarkerData) sarcoma_methylation_score.clone());
		}
		clone.setMethylation_score(sarcoma_methylation_scores);

		clone.setSelectedBiomarker(
				getSelectedBiomarker() != null ? (IntegratedBiomarkerData) getSelectedBiomarker().clone()
						: null);

		return clone;
	}

	public List<IntegratedBiomarkerData> getPurity() {
		if (purity != null) {
			purity.sort(null);
			return purity;
		} else {
			return new ArrayList<>();
		}
	}

	public void setPurity(List<IntegratedBiomarkerData> purity) {
		this.purity = purity;
	}

	public List<IntegratedBiomarkerData> getPloidy() {
		if (ploidy != null) {
			ploidy.sort(null);
			return ploidy;
		} else {
			return new ArrayList<>();
		}
	}

	public void setPloidy(List<IntegratedBiomarkerData> ploidy) {
		this.ploidy = ploidy;
	}

	public List<IntegratedBiomarkerData> getEntity() {
		if (entity != null) {
			entity.sort(null);
			return entity;
		} else {
			return new ArrayList<>();
		}
	}

	public void setEntity(List<IntegratedBiomarkerData> entity) {
		this.entity = entity;
	}

	public List<IntegratedBiomarkerData> getQuality() {
		if (quality != null) {
			quality.sort(null);
			return quality;
		} else {
			return new ArrayList<>();
		}
	}

	public void setQuality(List<IntegratedBiomarkerData> quality) {
		this.quality = quality;
	}

	public List<IntegratedBiomarkerData> getMutational_load() {
		if (mutational_load != null) {
			mutational_load.sort(null);
			return mutational_load;
		} else {
			return new ArrayList<>();
		}
	}

	public void setMutational_load(
			List<IntegratedBiomarkerData> mutational_load) {
		this.mutational_load = mutational_load;
	}

	public List<IntegratedBiomarkerData> getHrd_lst_tai() {
		if (hrd_lst_tai != null) {
			hrd_lst_tai.sort(null);
			return hrd_lst_tai;
		} else {
			return new ArrayList<>();
		}
	}

	public void setHrd_lst_tai(
			List<IntegratedBiomarkerData> hrd_lst_tai) {
		this.hrd_lst_tai = hrd_lst_tai;
	}

	public List<IntegratedBiomarkerData> getMsi() {
		if (msi != null) {
			msi.sort(null);
			return msi;
		} else {
			return new ArrayList<>();
		}
	}

	public void setMsi(List<IntegratedBiomarkerData> msi) {
		this.msi = msi;
	}

	public List<IntegratedBiomarkerData> getBasket() {
		if (basket != null) {
			basket.sort(null);
			return basket;
		} else {
			return new ArrayList<>();
		}
	}

	public void setBasket(List<IntegratedBiomarkerData> basket) {
		this.basket = basket;
	}

	public List<IntegratedBiomarkerData> getTop_art() {
		if (top_art != null) {
			top_art.sort(null);
			return top_art;
		} else {
			return new ArrayList<>();
		}
	}

	public void setTop_art(List<IntegratedBiomarkerData> top_art) {
		this.top_art = top_art;
	}

	public List<IntegratedBiomarkerData> getMutational_signature() {
		if (mutational_signature != null) {
			mutational_signature.sort(null);
			return mutational_signature;
		} else {
			return new ArrayList<>();
		}
	}

	public void setMutational_signature(
			List<IntegratedBiomarkerData> mutational_signature) {
		this.mutational_signature = mutational_signature;
	}

	public List<IntegratedBiomarkerData> getAltscore() {
		if (altscore != null) {
			altscore.sort(null);
			return altscore;
		} else {
			return new ArrayList<>();
		}
	}

	public void setAltscore(List<IntegratedBiomarkerData> altscore) {
		this.altscore = altscore;
	}

	public List<IntegratedBiomarkerData> getMutational_signatures() {
		if (mutational_signatures != null) {
			mutational_signatures.sort(null);
			return mutational_signatures;
		} else {
			return new ArrayList<>();
		}
	}

	public void setMutational_signatures(
			List<IntegratedBiomarkerData> mutational_signatures) {
		this.mutational_signatures = mutational_signatures;
	}

	public IntegratedBiomarkerData getNewestPurity() {
		if (getPurity().size() > 0) {
			getPurity().sort(null);
			return getPurity().get(getPurity().size() - 1);
		} else {
			return null;
		}
	}

	public IntegratedBiomarkerData getNewestAdditionalInformation() {
		if (getAdditional_information().size() > 0) {
			getAdditional_information().sort(null);
			return getAdditional_information().get(getAdditional_information().size() - 1);
		} else {
			return null;
		}
	}

	public IntegratedBiomarkerData getNewestBiomarkerByType(IBMTypeEnum type) {
		if (type != null) {
			switch (type) {
				case CNV:
					return new IntegratedBiomarkerData(null, null, getBiosample_id(), IBMTypeEnum.CNV,
							"CNV Plot",
							new ArrayList<>(), LocalDateTime.now(), "System", "", getPid(), false);
				case LST:
				case TAI:
				case HRD:
				case HRD_LST_TAI:
					return getNewestHrd_lst_tai();
				case MSI:
					return getNewestMsi();
				case TMB:
					return getNewestMutational_load();
				case INFO:
					return getNewestAdditionalInformation();
				case TUBO:
				case TOPART:
					return getNewestTop_art();
				case BASKET:
					return getNewestBasket();
				case ENTITY:
					return getNewestEntity();
				case QUALITY:
					return getNewestQuality();
				case PLOIDY:
					return getNewestPloidy();
				case PURITY:
					return getNewestPurity();
				case ALTSCORE:
					return getNewestAltscore();
				case MUT_SIGNATURE:
					return getNewestMutational_signature();
				case MUT_SIGNATURES:
					return getNewestMutational_signatures();
			}
		}
		return null;
	}

	public List<IntegratedBiomarkerData> getAdditionalInformationHistory() {
		IntegratedBiomarkerData newestAdditionalInformation = getNewestAdditionalInformation();
		return getAdditional_information().stream().filter(a -> a != newestAdditionalInformation)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public List<IntegratedBiomarkerData> getPurityHistory() {
		IntegratedBiomarkerData newestPurity = getNewestPurity();
		return getPurity().stream().filter(a -> a != newestPurity)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestPloidy() {
		if (getPloidy().size() > 0) {
			getPloidy().sort(null);
			return getPloidy().get(getPloidy().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getPloidyHistory() {
		IntegratedBiomarkerData newestPloidy = getNewestPloidy();
		return getPloidy().stream().filter(a -> a != newestPloidy)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestEntity() {
		if (getEntity().size() > 0) {
			getEntity().sort(null);
			return getEntity().get(getEntity().size() - 1);
		} else {
			return null;
		}
	}

	public IntegratedBiomarkerData getNewestQuality() {
		if (getQuality().size() > 0) {
			getQuality().sort(null);
			return getQuality().get(getQuality().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getEntityHistory() {
		IntegratedBiomarkerData newestEntity = getNewestEntity();
		return getEntity().stream().filter(a -> a != newestEntity)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public List<IntegratedBiomarkerData> getQualityHistory() {
		IntegratedBiomarkerData newestQuality = getNewestQuality();
		return getQuality().stream().filter(a -> a != newestQuality)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestMutational_load() {
		if (getMutational_load().size() > 0) {
			getMutational_load().sort(null);
			return getMutational_load().get(getMutational_load().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getMutational_loadHistory() {
		IntegratedBiomarkerData newestMutationalLoad = getNewestMutational_load();
		return getMutational_load().stream().filter(a -> a != newestMutationalLoad)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate()))
				.collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestHrd_lst_tai() {
		if (getHrd_lst_tai().size() > 0) {
			getHrd_lst_tai().sort(null);
			return getHrd_lst_tai().get(getHrd_lst_tai().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getHrd_lst_taiHistory() {
		IntegratedBiomarkerData newestHrdLstTai = getNewestHrd_lst_tai();
		return getHrd_lst_tai().stream().filter(a -> a != newestHrdLstTai)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate()))
				.collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestMsi() {
		if (getMsi().size() > 0) {
			getMsi().sort(null);
			return getMsi().get(getMsi().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getMsiHistory() {
		IntegratedBiomarkerData newestMsi = getNewestMsi();
		return getMsi().stream().filter(a -> a != newestMsi)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestBasket() {
		if (getBasket().size() > 0) {
			getBasket().sort(null);
			return getBasket().get(getBasket().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getBasketHistory() {
		IntegratedBiomarkerData newestBasket = getNewestBasket();
		return getBasket().stream().filter(a -> a != newestBasket)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestTop_art() {
		if (getTop_art().size() > 0) {
			getTop_art().sort(null);
			return getTop_art().get(getTop_art().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getTop_artHistory() {
		IntegratedBiomarkerData newestTopArt = getNewestTop_art();
		return getTop_art().stream().filter(a -> a != newestTopArt)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestAltscore() {
		if (getAltscore().size() > 0) {
			getAltscore().sort(null);
			return getAltscore().get(getAltscore().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getAltscoreHistory() {
		IntegratedBiomarkerData newestAltscore = getNewestAltscore();
		return getAltscore().stream().filter(a -> a != newestAltscore)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate())).collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestMutational_signature() {
		if (getMutational_signature().size() > 0) {
			getMutational_signature().sort(null);
			return getMutational_signature().get(getMutational_signature().size() - 1);
		} else {
			return null;
		}
	}

	public IntegratedBiomarkerData getNewestMethylationScore() {
		if (getMethylation_score().size() > 0) {
			getMethylation_score().sort(null);
			return getMethylation_score().get(getMethylation_score().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getSarcomaMethylationScoreHistory() {
		IntegratedBiomarkerData newestMethylationScore = getNewestMethylationScore();
		return getMethylation_score().stream().filter(a -> a != newestMethylationScore)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate()))
				.collect(Collectors.toList());
	}

	public List<IntegratedBiomarkerData> getMutational_signatureHistory() {
		IntegratedBiomarkerData newestMutationalSignature = getNewestMutational_signature();
		return getMutational_signature().stream().filter(a -> a != newestMutationalSignature)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate()))
				.collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestMutational_signatures() {
		if (getMutational_signatures().size() > 0) {
			getMutational_signatures().sort(null);
			return getMutational_signatures().get(getMutational_signatures().size() - 1);
		} else {
			return null;
		}
	}

	public List<IntegratedBiomarkerData> getMutational_signaturesHistory() {
		IntegratedBiomarkerData newestMutationalSignatures = getNewestMutational_signatures();
		return getMutational_signatures().stream().filter(a -> a != newestMutationalSignatures)
				.sorted((o1, o2) -> o2.getDate().compareTo(o1.getDate()))
				.collect(Collectors.toList());
	}

	public IntegratedBiomarkerData getNewestEntryByType(IBMTypeEnum type) {
		if (type == IBMTypeEnum.PURITY) {
			return getNewestPurity();
		}
		if (type == IBMTypeEnum.PLOIDY) {
			return getNewestPloidy();
		}
		if (type == IBMTypeEnum.ENTITY) {
			return getNewestEntity();
		}
		if (type == IBMTypeEnum.QUALITY) {
			return getNewestQuality();
		}
		if (type == IBMTypeEnum.TMB) {
			return getNewestMutational_load();
		}
		if (type == IBMTypeEnum.HRD_LST_TAI) {
			return getNewestHrd_lst_tai();
		}
		if (type == IBMTypeEnum.MSI) {
			return getNewestMsi();
		}
		if (type == IBMTypeEnum.BASKET) {
			return getNewestBasket();
		}
		if (type == IBMTypeEnum.TOPART) {
			return getNewestTop_art();
		}
		if (type == IBMTypeEnum.ALTSCORE) {
			return getNewestAltscore();
		}
		if (type == IBMTypeEnum.MUT_SIGNATURES) {
			return getNewestMutational_signatures();
		}
		if (type == IBMTypeEnum.MUT_SIGNATURE) {
			return getNewestMutational_signature();
		}
		if (type == IBMTypeEnum.INFO) {
			return getNewestAdditionalInformation();
		}
		if (type == IBMTypeEnum.METHYLATION_SCORE) {
			return getNewestMethylationScore();
		}
		return new IntegratedBiomarkerData();
	}

	@Override
	public int compareTo(IBMs other) {
		// compareTo should return < 0 if this is supposed to be
		// less than other, > 0 if this is supposed to be greater than
		// other and 0 if they are supposed to be equal
		return this.getBiosample_id().compareTo(other.getBiosample_id());
	}
}
