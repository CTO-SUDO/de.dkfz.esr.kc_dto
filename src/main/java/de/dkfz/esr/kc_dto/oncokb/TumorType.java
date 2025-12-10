package de.dkfz.esr.kc_dto.oncokb;



import de.dkfz.esr.json_library.GsonClass;

public class TumorType extends GsonClass {

	private TumorType children;
	private String code;
	private String color;
	private Integer id;
	private Integer level;
	private MainType mainType;
	private String name;
	private String parent;
	private String tissue;
	private String tumorForm;

	public TumorType() {
	}

	public TumorType(TumorType children, String code, String color, Integer id, Integer level,
			MainType mainType, String name, String parent, String tissue, String tumorForm) {
		this.children = children;
		this.code = code;
		this.color = color;
		this.id = id;
		this.level = level;
		this.mainType = mainType;
		this.name = name;
		this.parent = parent;
		this.tissue = tissue;
		this.tumorForm = tumorForm;
	}

	public TumorType getChildren() {
		return children;
	}

	public void setChildren(TumorType children) {
		this.children = children;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getLevel() {
		return level;
	}

	public void setLevel(Integer level) {
		this.level = level;
	}

	public MainType getMainType() {
		return mainType;
	}

	public void setMainType(MainType mainType) {
		this.mainType = mainType;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	public String getTissue() {
		return tissue;
	}

	public void setTissue(String tissue) {
		this.tissue = tissue;
	}

	public String getTumorForm() {
		return tumorForm;
	}

	public void setTumorForm(String tumorForm) {
		this.tumorForm = tumorForm;
	}
}
