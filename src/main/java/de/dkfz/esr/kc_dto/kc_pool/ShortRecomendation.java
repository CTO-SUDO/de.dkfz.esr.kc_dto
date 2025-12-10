package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import java.util.Objects;
import java.util.UUID;

public class ShortRecomendation extends GsonClass implements Cloneable,
		Comparable<ShortRecomendation> {

	private UUID recommendation_id;
	private Integer order_nr;
	private Boolean selected;

	public ShortRecomendation() {
	}

	public ShortRecomendation(UUID recommendation_id, Integer order_nr, Boolean selected) {
		this.recommendation_id = recommendation_id;
		this.order_nr = order_nr;
		this.selected = selected;
	}

	public UUID getRecommendation_id() {
		return recommendation_id;
	}

	public void setRecommendation_id(UUID recommendation_id) {
		this.recommendation_id = recommendation_id;
	}

	public Integer getOrder_nr() {
		return order_nr;
	}

	public void setOrder_nr(Integer order_nr) {
		this.order_nr = order_nr;
	}

	public Boolean getSelected() {
		return selected;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected;
	}


	@Override
	public int compareTo(ShortRecomendation other) {
		return this.getOrder_nr().compareTo(other.getOrder_nr());
	}

	@Override
	public int hashCode() {
		return Objects
				.hash(recommendation_id, order_nr, selected);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			ShortRecomendation s = (ShortRecomendation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public ShortRecomendation clone() throws CloneNotSupportedException {
		return (ShortRecomendation) super.clone();
	}
}
