package entity;

import java.util.Comparator;

import agp_M1_tahiti.api.TextuelRequest;

public abstract class AbstractSite {
	private int id_site;
	private String name;
	// idPosition
	private int position;
	private float score;
	private String description;
	
	public AbstractSite(int id_site, String name, int position,float score,String description) {
		this.id_site = id_site;
		this.name = name;
		this.position = position;
		this.score = score;
		this.description = description;
	}
	public AbstractSite(int id_site, String name, int position) {
		this.id_site = id_site;
		this.name = name;
		this.position = position;
	}
	public String getDescription()
	{
		return description;
	}

	public int getId_site() {
		return id_site;
	}

	public void setId_site(int id_site) {
		this.id_site = id_site;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public int getPosition() {
		return position;
	}
	public void setPosition(int position) {
		this.position = position;
	}
	public abstract boolean hasFee();

	public float getScore() {
		return score;
	}

	public void setScore(float score) {
		this.score = score;
	}

	public void setDescription(String description) {
		this.description = description;
	}



}
