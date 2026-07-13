package hr.algebra.projekt2.moduls;

import java.util.Date;

public class Run {
    private int id;
    private Skater skater;
    private String name;
    private Date date;
    private String tricks;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Skater getSkater() {
        return skater;
    }

    public void setSkater(Skater skater) {
        this.skater = skater;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTricks() {
        return tricks;
    }

    public void setTricks(String tricks) {
        this.tricks = tricks;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
