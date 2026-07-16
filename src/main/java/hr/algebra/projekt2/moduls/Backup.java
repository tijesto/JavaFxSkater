package hr.algebra.projekt2.moduls;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "backup")
public class Backup {

    private List<Skater> skaters;

    private List<Run> runs;

    private List<User> users;

    private List<Brand> brands;

    private List<Competition> competitions;

    private List<Trick> tricks;

    private List<SkatePark> skateparks;

    public Backup() {
    }

    public Backup(List<Skater> skaters, List<Run> runs, List<User> users, List<Brand> brands, List<Competition> competitions, List<Trick> tricks, List<SkatePark> skateparks) {
        this.skaters = skaters;
        this.runs = runs;
        this.users = users;
        this.brands = brands;
        this.competitions = competitions;
        this.tricks = tricks;
        this.skateparks = skateparks;
    }

    @XmlElementWrapper(name = "skaters")
    @XmlElement(name = "skater")
    public List<Skater> getSkaters() {
        return skaters;
    }

    public void setSkaters(List<Skater> skaters) {
        this.skaters = skaters;
    }

    @XmlElementWrapper(name = "skateParks")
    @XmlElement(name = "skateParks")
    public List<SkatePark> getSkateparks() {
        return skateparks;
    }

    public void setSkateparks(List<SkatePark> skateparks) {
        this.skateparks = skateparks;
    }

    @XmlElementWrapper(name = "tricks")
    @XmlElement(name = "trick")
    public List<Trick> getTricks() {
        return tricks;
    }

    public void setTricks(List<Trick> tricks) {
        this.tricks = tricks;
    }

    @XmlElementWrapper(name = "competitions")
    @XmlElement(name = "competition")
    public List<Competition> getCompetitions() {
        return competitions;
    }

    public void setCompetitions(List<Competition> competitions) {
        this.competitions = competitions;
    }

    @XmlElementWrapper(name = "brands")
    @XmlElement(name = "brand")
    public List<Brand> getBrands() {
        return brands;
    }

    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }

    @XmlElementWrapper(name = "users")
    @XmlElement(name = "user")
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    @XmlElementWrapper(name = "runs")
    @XmlElement(name = "run")
    public List<Run> getRuns() {
        return runs;
    }

    public void setRuns(List<Run> runs) {
        this.runs = runs;
    }
}
