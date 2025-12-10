package de.dkfz.esr.kc_dto.kc_pool;



import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MutSigPlots extends GsonClass {

	private String sample_id;
	private String pid;
	private String file_name;
	private BigDecimal file_size;
	private String file_type;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	private LocalDateTime file_date;

	private byte[] file;

	public MutSigPlots() {
	}

	public MutSigPlots(String sample_id, String pid,
			String file_name, BigDecimal file_size, String file_type,
			LocalDateTime file_date, byte[] file) {
		this.sample_id = sample_id;
		this.pid = pid;
		this.file_name = file_name;
		this.file_size = file_size;
		this.file_type = file_type;
		this.file_date = file_date;
		this.file = file;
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

	public LocalDateTime getFile_date() {
		return file_date;
	}

	public void setFile_date(LocalDateTime file_date) {
		this.file_date = file_date;
	}

	public byte[] getFile() {
		return file;
	}

	public void setFile(byte[] file) {
		this.file = file;
	}
}
