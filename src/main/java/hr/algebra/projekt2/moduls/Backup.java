package hr.algebra.projekt2.moduls;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "backup")
public class Backup {
    @XmlElementWrapper(name = "skaters")
    @XmlElement(name = "skater")
    private List<Skater> skaters;

    @XmlElementWrapper(name = "runs")
    @XmlElement(name = "run")
    private List<Run> runs;

    @XmlElementWrapper(name = "users")
    @XmlElement(name = "user")
    private List<User> users;

    @XmlElementWrapper(name = "brands")
    @XmlElement(name = "brand")
    private List<Brand> brands;

    @XmlElementWrapper(name = "competitions")
    @XmlElement(name = "competition")
    private List<Competition> competitions;

    @XmlElementWrapper(name = "tricks")
    @XmlElement(name = "trick")
    private List<Trick> tricks;

    @XmlElementWrapper(name = "skateParks")
    @XmlElement(name = "skateParks")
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
}
