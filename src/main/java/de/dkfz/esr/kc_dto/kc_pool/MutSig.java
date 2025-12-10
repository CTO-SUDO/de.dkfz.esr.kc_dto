package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.math.BigDecimal;

public class MutSig extends GsonClass implements Comparable<MutSig> {

	private String pid;
	private String sample;
	private String mutational_signature_sample;

	private String mutational_signature;
	private BigDecimal exposure;
	private BigDecimal normalised_upper_boarder;
	private BigDecimal relative_upper_boarder;
	private BigDecimal relative_lower_border;
	private BigDecimal normalised_lower_boarder;
	private BigDecimal normalised_exposure;
	private BigDecimal lower_boarder;
	private BigDecimal upper_boarder;

	public MutSig() {
	}

	public MutSig(String pid, String sample, String mutational_signature_sample,
			String mutational_signature,
			BigDecimal exposure, BigDecimal normalised_upper_boarder,
			BigDecimal relative_upper_boarder,
			BigDecimal relative_lower_border, BigDecimal normalised_lower_boarder,
			BigDecimal normalised_exposure, BigDecimal lower_boarder, BigDecimal upper_boarder) {
		this.pid = pid;
		this.sample = sample;
		this.mutational_signature_sample = mutational_signature_sample;
		this.mutational_signature = mutational_signature;
		this.exposure = exposure;
		this.normalised_upper_boarder = normalised_upper_boarder;
		this.relative_upper_boarder = relative_upper_boarder;
		this.relative_lower_border = relative_lower_border;
		this.normalised_lower_boarder = normalised_lower_boarder;
		this.normalised_exposure = normalised_exposure;
		this.lower_boarder = lower_boarder;
		this.upper_boarder = upper_boarder;
	}

	public int getSampleOrderNo() {
		switch (getMutational_signature_sample()) {
			case "Valid_gen":
				return 1;
			case "Valid_abs":
				return 2;
			case "Valid_norm":
				return 3;
			case "Artif_gen":
				return 4;
			case "Artif_abs":
				return 5;
			case "Artif_norm":
				return 6;
			default:
				return 99;
		}
	}
	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getMutational_signature_sample() {
		return mutational_signature_sample;
	}

	public void setMutational_signature_sample(String mutational_signature_sample) {
		this.mutational_signature_sample = mutational_signature_sample;
	}

	public String getMutational_signature() {
		return mutational_signature;
	}

	public void setMutational_signature(String mutational_signature) {
		this.mutational_signature = mutational_signature;
	}

	public BigDecimal getExposure() {
		return exposure;
	}

	public void setExposure(BigDecimal exposure) {
		this.exposure = exposure;
	}

	public BigDecimal getNormalised_upper_boarder() {
		return normalised_upper_boarder;
	}

	public void setNormalised_upper_boarder(BigDecimal normalised_upper_boarder) {
		this.normalised_upper_boarder = normalised_upper_boarder;
	}

	public BigDecimal getRelative_upper_boarder() {
		return relative_upper_boarder;
	}

	public void setRelative_upper_boarder(BigDecimal relative_upper_boarder) {
		this.relative_upper_boarder = relative_upper_boarder;
	}

	public BigDecimal getRelative_lower_border() {
		return relative_lower_border;
	}

	public void setRelative_lower_border(BigDecimal relative_lower_border) {
		this.relative_lower_border = relative_lower_border;
	}

	public BigDecimal getNormalised_lower_boarder() {
		return normalised_lower_boarder;
	}

	public void setNormalised_lower_boarder(BigDecimal normalised_lower_boarder) {
		this.normalised_lower_boarder = normalised_lower_boarder;
	}

	public BigDecimal getNormalised_exposure() {
		return normalised_exposure;
	}

	public void setNormalised_exposure(BigDecimal normalised_exposure) {
		this.normalised_exposure = normalised_exposure;
	}

	public BigDecimal getLower_boarder() {
		return lower_boarder;
	}

	public void setLower_boarder(BigDecimal lower_boarder) {
		this.lower_boarder = lower_boarder;
	}

	public BigDecimal getUpper_boarder() {
		return upper_boarder;
	}

	public void setUpper_boarder(BigDecimal upper_boarder) {
		this.upper_boarder = upper_boarder;
	}

	@Override
	public int compareTo(MutSig o) {
		if (getExposure() == null || o.getExposure() == null) {
			return 0;
		}
		return getExposure().compareTo(o.getExposure());
	}
}
