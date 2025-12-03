package entity;

public class HistoricalSite extends AbstractSite {

	public HistoricalSite(int id_site, String name, int position,float score,String description) {
		super(id_site, name, position,score, description);
		// TODO Auto-generated constructor stub
	}
	public HistoricalSite(int id_site, String name, int position) {
		super(id_site, name, position);
	}

	@Override
	public boolean hasFee() {
		// TODO Auto-generated method stub
		return false;
	}

	
}
