package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.expressionbuilder.DrugExpressionLevel1;
import org.jsoup.Jsoup;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Recommendation extends GsonClass implements Cloneable, Comparable<Recommendation> {

	private String pid;
	private UUID id;
	private Integer order_nr;
	private Integer priority;
	private Integer priority_index;
	private String basket;
	private DrugExpressionLevel1 function;
	private String free_text;
	private String cumulative_evidence;
	private List<RecommendationTrial> trials;
	private Boolean selected;
	private String user;
	private transient boolean edited;

	public Recommendation(String pid, UUID id, Integer order_nr, Integer priority,
			Integer priority_index, String basket,
			DrugExpressionLevel1 function, String free_text, String cumulative_evidence,
			List<RecommendationTrial> trials, Boolean selected, String user) {
		this.pid = pid;
		this.id = id;
		this.order_nr = order_nr;
		this.priority = priority;
		this.priority_index = priority_index;
		this.basket = basket;
		this.function = function;
		this.free_text = free_text;
		this.cumulative_evidence = cumulative_evidence;
		this.trials = trials;
		this.selected = selected;
		this.user = user;
		this.edited = false;
	}

	public Recommendation() {
		this.function = new DrugExpressionLevel1();
		this.trials = new ArrayList<>();
		this.edited = false;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Integer getOrder_nr() {
		return order_nr;
	}

	public void setOrder_nr(Integer order_nr) {
		this.order_nr = order_nr;
	}

	public Integer getPriority() {
		return priority;
	}

	public void setPriority(Integer priority) {
		this.priority = priority;
	}

	public Integer getPriority_index() {
		return priority_index;
	}

	public void setPriority_index(Integer priority_index) {
		this.priority_index = priority_index;
	}

	public String getBasket() {
		return basket;
	}

	public void setBasket(String basket) {
		this.basket = basket;
	}

	public DrugExpressionLevel1 getFunction() {
		return function;
	}

	public void setFunction(DrugExpressionLevel1 function) {
		this.function = function;
	}

	public String getFree_text() {
		return free_text;
	}

	public void setFree_text(String free_text) {
		this.free_text = free_text;
	}

	public String getCumulative_evidence() {
		return cumulative_evidence;
	}

	public void setCumulative_evidence(String cumulative_evidence) {
		this.cumulative_evidence = cumulative_evidence;
	}

	public List<RecommendationTrial> getTrials() {
		return trials;
	}

	public void setTrials(List<RecommendationTrial> trials) {
		this.trials = trials;
	}

	public Boolean getSelected() {
		return selected;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected;
	}

	@Override
	public int compareTo(Recommendation other) {
		return this.getOrder_nr().compareTo(other.getOrder_nr());
	}

	@Override
	public int hashCode() {
		if (trials != null) {
			trials.sort(null);
		} else {
			trials = new ArrayList<>();
		}
		return Objects
				.hash(pid, id, order_nr, priority, priority_index, basket, function, free_text,
						cumulative_evidence, trials, selected);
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
			Recommendation s = (Recommendation) o;
			return this.hashCode() == s.hashCode();
		}
		return false;
	}

	@Override
	public Recommendation clone() throws CloneNotSupportedException {
		Recommendation clone = (Recommendation) super.clone();

		clone.setFunction(getFunction().clone());

		if (this.getTrials() != null) {
			List<RecommendationTrial> trials = new ArrayList<>();
			for (RecommendationTrial trial : this.getTrials()) {
				trials.add(trial.clone());
			}
			clone.setTrials(trials);
		} else {
			clone.setTrials(null);
		}

		return clone;
	}

	public boolean isEdited() {
		return edited;
	}

	public void setEdited(boolean edited) {
		this.edited = edited;
	}

	public String getFreetextUnformated() {
		return Jsoup.parse(getFree_text()).text();
	}
}
