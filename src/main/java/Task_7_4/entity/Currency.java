package Task_7_4.entity;
import jakarta.persistence.*;

@Entity
@Table(name="currency")
public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "abbreviation")
    private String abbreviation;
    @Column(name = "name")
    private String name;
    @Column(name="rate")
    private double rate;

    public Currency(String abbreviation, String name , double rate){
        this.abbreviation = abbreviation;
        this.name = name;
        this.rate = rate;
    }
    public Currency() {
    }

    public int getId() {
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    
    public String getAbbreviation() {
        return abbreviation;
    }
    
    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public double getRate(){
        return rate;
    }
    public void setRate(double rate){
        this.rate = rate;
    }

    @Override
    public String toString() {
        return abbreviation + " - " + name;
    }
}
