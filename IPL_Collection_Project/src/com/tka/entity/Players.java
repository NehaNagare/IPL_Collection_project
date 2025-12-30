package com.tka.entity;

public class Players {

    private int id;
    private int jerseyNo;
    private String p_name;
    private int wickets;
    private String tname;

	public Players(int id, int jerseyNo, String p_name,  int wickets,String tname) {
        this.id = id;
        this.jerseyNo = jerseyNo;
        this.p_name = p_name;
        this.wickets = wickets;
        this.tname=tname;
    }

    public String getTname() {
		return tname;
	}

	public void setTname(String tname) {
		this.tname = tname;
	}


    public String getP_name() {
        return p_name;
    }

    public int getWickets() {
        return wickets;
    }
}
