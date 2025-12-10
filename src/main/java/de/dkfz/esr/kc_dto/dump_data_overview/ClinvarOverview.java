package de.dkfz.esr.kc_dto.dump_data_overview;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.io.Serializable;
import java.time.LocalDateTime;

public class ClinvarOverview extends GsonClass implements Serializable {

	private int chr1;
	private int chr2;
	private int chr3;
	private int chr4;
	private int chr5;
	private int chr6;
	private int chr7;
	private int chr8;
	private int chr9;
	private int chr10;
	private int chr11;
	private int chr12;
	private int chr13;
	private int chr14;
	private int chr15;
	private int chr16;
	private int chr17;
	private int chr18;
	private int chr19;
	private int chr20;
	private int chr21;
	private int chr22;
	private int chrx;
	private int chry;
	private int sum;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime date;

	public ClinvarOverview() {
	}

	public ClinvarOverview(int chr1, int chr2, int chr3, int chr4, int chr5, int chr6, int chr7,
			int chr8, int chr9, int chr10, int chr11, int chr12, int chr13, int chr14, int chr15,
			int chr16,
			int chr17, int chr18, int chr19, int chr20, int chr21, int chr22, int chrx, int chry, int sum,
			LocalDateTime date) {
		this.chr1 = chr1;
		this.chr2 = chr2;
		this.chr3 = chr3;
		this.chr4 = chr4;
		this.chr5 = chr5;
		this.chr6 = chr6;
		this.chr7 = chr7;
		this.chr8 = chr8;
		this.chr9 = chr9;
		this.chr10 = chr10;
		this.chr11 = chr11;
		this.chr12 = chr12;
		this.chr13 = chr13;
		this.chr14 = chr14;
		this.chr15 = chr15;
		this.chr16 = chr16;
		this.chr17 = chr17;
		this.chr18 = chr18;
		this.chr19 = chr19;
		this.chr20 = chr20;
		this.chr21 = chr21;
		this.chr22 = chr22;
		this.chrx = chrx;
		this.chry = chry;
		this.sum = sum;
		this.date = date;
	}

	public ClinvarOverview(int sum, LocalDateTime date) {
		this.sum = sum;
		this.date = date;
	}

	public int getChr1() {
		return chr1;
	}

	public void setChr1(int chr1) {
		this.chr1 = chr1;
	}

	public int getChr2() {
		return chr2;
	}

	public void setChr2(int chr2) {
		this.chr2 = chr2;
	}

	public int getChr3() {
		return chr3;
	}

	public void setChr3(int chr3) {
		this.chr3 = chr3;
	}

	public int getChr4() {
		return chr4;
	}

	public void setChr4(int chr4) {
		this.chr4 = chr4;
	}

	public int getChr5() {
		return chr5;
	}

	public void setChr5(int chr5) {
		this.chr5 = chr5;
	}

	public int getChr6() {
		return chr6;
	}

	public void setChr6(int chr6) {
		this.chr6 = chr6;
	}

	public int getChr7() {
		return chr7;
	}

	public void setChr7(int chr7) {
		this.chr7 = chr7;
	}

	public int getChr8() {
		return chr8;
	}

	public void setChr8(int chr8) {
		this.chr8 = chr8;
	}

	public int getChr9() {
		return chr9;
	}

	public void setChr9(int chr9) {
		this.chr9 = chr9;
	}

	public int getChr10() {
		return chr10;
	}

	public void setChr10(int chr10) {
		this.chr10 = chr10;
	}

	public int getChr11() {
		return chr11;
	}

	public void setChr11(int chr11) {
		this.chr11 = chr11;
	}

	public int getChr12() {
		return chr12;
	}

	public void setChr12(int chr12) {
		this.chr12 = chr12;
	}

	public int getChr13() {
		return chr13;
	}

	public void setChr13(int chr13) {
		this.chr13 = chr13;
	}

	public int getChr14() {
		return chr14;
	}

	public void setChr14(int chr14) {
		this.chr14 = chr14;
	}

	public int getChr15() {
		return chr15;
	}

	public void setChr15(int chr15) {
		this.chr15 = chr15;
	}

	public int getChr16() {
		return chr16;
	}

	public void setChr16(int chr16) {
		this.chr16 = chr16;
	}

	public int getChr17() {
		return chr17;
	}

	public void setChr17(int chr17) {
		this.chr17 = chr17;
	}

	public int getChr18() {
		return chr18;
	}

	public void setChr18(int chr18) {
		this.chr18 = chr18;
	}

	public int getChr19() {
		return chr19;
	}

	public void setChr19(int chr19) {
		this.chr19 = chr19;
	}

	public int getChr20() {
		return chr20;
	}

	public void setChr20(int chr20) {
		this.chr20 = chr20;
	}

	public int getChr21() {
		return chr21;
	}

	public void setChr21(int chr21) {
		this.chr21 = chr21;
	}

	public int getChr22() {
		return chr22;
	}

	public void setChr22(int chr22) {
		this.chr22 = chr22;
	}

	public int getChrx() {
		return chrx;
	}

	public void setChrx(int chrx) {
		this.chrx = chrx;
	}

	public int getChry() {
		return chry;
	}

	public void setChry(int chry) {
		this.chry = chry;
	}

	public int getSum() {
		return sum;
	}

	public void setSum(int sum) {
		this.sum = sum;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}


}

