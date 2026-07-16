package hr.algebra.projekt2.moduls;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import java.util.Date;
import java.util.List;

@XmlRootElement
public class Skater {
    private int id;
    private String name;
    private String nickname;
    private String stance;
    private Date birthDate;
    private String nationality;
    private String photo;
    private List<Trick> tricks;
    private List<SkatePark> skateParks;
    private List<Brand> brands;
    private List<Competition> competitions;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getStance() {
        return stance;
    }

    public void setStance(String stance) {
        this.stance = stance;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    @XmlElementWrapper(name = "tricks")
    @XmlElement(name = "trick")
    public List<Trick> getTricks() {
        return tricks;
    }

    public void setTricks(List<Trick> tricks) {
        this.tricks = tricks;
    }

    @XmlElementWrapper(name = "skateParks")
    @XmlElement(name = "skatePark")
    public List<SkatePark> getSkateParks() {
        return skateParks;
    }

    public void setSkateParks(List<SkatePark> skateParks) {
        this.skateParks = skateParks;
    }

    @XmlElementWrapper(name = "brands")
    @XmlElement(name = "brand")
    public List<Brand> getBrands() {
        return brands;
    }

    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }

    @XmlElementWrapper(name = "competitions")
    @XmlElement(name = "competitions")
    public List<Competition> getCompetitions() {
        return competitions;
    }

    public void setCompetitions(List<Competition> competitions) {
        this.competitions = competitions;
    }

    @Override
    public String toString() {
        return name;
    }
}
