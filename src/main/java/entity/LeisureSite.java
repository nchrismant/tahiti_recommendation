package entity;

public class LeisureSite extends AbstractSite {

	public LeisureSite(int id_site, String name, int position,float score,String description) {
		super(id_site, name, position,score, description);
		// TODO Auto-generated constructor stub
	}
	public LeisureSite(int id_site, String name, int position) {
		super(id_site, name, position);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean hasFee() {
		// TODO Auto-generated method stub
		return true;
	}

}
