package de.dkfz.esr.kc_dto.oncokb;



import com.google.gson.annotations.SerializedName;
import de.dkfz.esr.json_library.GsonClass;

public class ArticleAbstract extends GsonClass {

	@SerializedName("abstract")
	private String _abstract;
	private String link;

	public ArticleAbstract() {
	}

	public ArticleAbstract(String _abstract, String link) {
		this._abstract = _abstract;
		this.link = link;
	}

	public String get_abstract() {
		return _abstract;
	}

	public void set_abstract(String _abstract) {
		this._abstract = _abstract;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}
}
