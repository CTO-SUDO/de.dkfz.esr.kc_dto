package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class CnvPlots extends GsonClass {

	private UUID id;
	private String sample_id;
	private String pid;
	private String file_name;
	private BigDecimal file_size;
	private String file_type;
	private Boolean cnv_plot_baf;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime file_date;
	private String source;

	private byte[] file;

	public CnvPlots() {
	}

	public CnvPlots(UUID id, String sample_id, String pid,
			String file_name, BigDecimal file_size, String file_type, boolean cnv_plot_baf,
			LocalDateTime file_date, String source, byte[] file) {
		this.id = id;
		this.sample_id = sample_id;
		this.pid = pid;
		this.file_name = file_name;
		this.file_size = file_size;
		this.file_type = file_type;
		this.cnv_plot_baf = cnv_plot_baf;
		this.file_date = file_date;
		this.source = source;
		this.file = file;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getSample_id() {
		return sample_id;
	}

	public void setSample_id(String sample_id) {
		this.sample_id = sample_id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getFile_name() {
		return file_name;
	}

	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}

	public BigDecimal getFile_size() {
		return file_size;
	}

	public void setFile_size(BigDecimal file_size) {
		this.file_size = file_size;
	}

	public String getFile_type() {
		return file_type;
	}

	public void setFile_type(String file_type) {
		this.file_type = file_type;
	}

	public Boolean isCnv_plot_baf() {
		return cnv_plot_baf;
	}

	public void setCnv_plot_baf(Boolean cnv_plot_baf) {
		this.cnv_plot_baf = cnv_plot_baf;
	}

	public LocalDateTime getFile_date() {
		return file_date;
	}

	public void setFile_date(LocalDateTime file_date) {
		this.file_date = file_date;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public byte[] getFile() {
		return file;
	}

	public void setFile(byte[] file) {
		this.file = file;
	}
}
