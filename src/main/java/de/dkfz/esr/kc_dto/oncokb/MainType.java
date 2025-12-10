package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;

public class MainType extends GsonClass {

	private Integer id;
	private String name;
	private String tumorForm;

	public MainType(Integer id, String name, String tumorForm) {
		this.id = id;
		this.name = name;
		this.tumorForm = tumorForm;
	}

	public MainType() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTumorForm() {
		return tumorForm;
	}

	public void setTumorForm(String tumorForm) {
		this.tumorForm = tumorForm;
	}
}
