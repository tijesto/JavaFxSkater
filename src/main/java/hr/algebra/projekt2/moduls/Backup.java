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

    public Backup() {
    }

    public Backup(List<Skater> skaters, List<Run> runs, List<User> users) {
        this.skaters = skaters;
        this.runs = runs;
        this.users = users;
    }
}
