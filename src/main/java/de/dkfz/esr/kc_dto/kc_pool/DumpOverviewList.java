package de.dkfz.esr.kc_dto.kc_pool;



import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.kc_dto.enums.KnowledgeBaseEnum;
import java.util.ArrayList;
import java.util.List;

public class DumpOverviewList extends GsonClass {

	private List<DumpOverview> dump_overview;

	public DumpOverviewList(List<DumpOverview> dump_overview) {
		this.dump_overview = dump_overview;
	}

	public DumpOverviewList() {
		dump_overview = new ArrayList<>();
	}

	public List<DumpOverview> getDump_overview() {
		return dump_overview;
	}

	public void setDump_overview(List<DumpOverview> dump_overview) {
		this.dump_overview = dump_overview;
	}

	public DumpOverview getOverview(KnowledgeBaseEnum knowledgebase) {
		if (dump_overview != null && dump_overview.stream()
				.anyMatch(a -> a.getKnowledgebase().equals(knowledgebase))) {
			return dump_overview.stream().filter(a -> a.getKnowledgebase().equals(knowledgebase))
					.findFirst().get();
		} else {
			return null;
		}
	}

}
