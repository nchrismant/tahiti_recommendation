package beans;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import simulation.Simulation;
import simulation.SimulationEntry;



@ManagedBean
@SessionScoped
public class EntryBean {
	private SimulationEntry entry = new SimulationEntry();
	
	private Simulation simulation = new Simulation();

	public EntryBean() {
	}
	
	public String startSimulation() {
		simulation.setSimulationEntry(entry);
//		simulation.buildBank();
		simulation.simulate();
		return "result?faces-redirect=true";
	}
	
	public SimulationEntry getEntry() {
		return entry;
	}

	public void setEntry(SimulationEntry entry) {
		this.entry = entry;
	}
	
	public Simulation getSimulation() {
		return simulation;
	}

	public void setSimulation(Simulation simulation) {
		this.simulation = simulation;
	}

	
	public int getDays() {
		return entry.getDays();
	}

	public void setDays(int days) {
		entry.setDays(days);;
	}

	public int getBudget() {
		return entry.getBudget();
	}

	public void setBudget(int budget) {
		entry.setBudget(budget);
	}

	public String getQuery() {
		return entry.getQuery();
	}

	public void setQuery(String query) {
		entry.setQuery(query);
	}

	public int getMaxConfort() {
		return entry.getMaxConfort();
	}

	public void setMaxConfort(int maxConfort) {
		entry.setMaxConfort(maxConfort);
	}

	public String getActivityType() {
		return entry.getActivityType();
	}

	public void setActivityType(String activityType) {
		entry.setActivityType(activityType);
	}

}
