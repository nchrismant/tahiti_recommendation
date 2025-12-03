package simulation;

import java.util.ArrayList;

public class SimulationEntry {
	private int days;
	private int budget;
	private String query;
	private int maxConfort;
	private String activityType;
	
    public SimulationEntry() {
    }
	
	public SimulationEntry(int days, int budget, String query, int maxConfort, String activityType) {
		this.days = days;
		this.budget = budget;
		this.query = query;
		this.maxConfort = maxConfort;
		this.activityType = activityType;
	}
	
	public void simulateEntry() {
		this.days = 4;
		this.budget = 2000;
		this.query = "ile de tahiti";
		this.maxConfort = 2;
		this.activityType = "historical";
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public int getBudget() {
		return budget;
	}

	public void setBudget(int budget) {
		this.budget = budget;
	}

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public int getMaxConfort() {
		return maxConfort;
	}

	public void setMaxConfort(int maxConfort) {
		this.maxConfort = maxConfort;
	}

	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}
}
