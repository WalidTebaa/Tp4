package entities;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    // Constructeurs
    public Salle() {
    }

    public Salle(String code) {
        this.code = code;
    }

    public Salle(String code, List<Machine> machines) {
        this.code = code;
        this.machines = machines;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;  // ✅ Retourne la vraie valeur
    }

    public void setCode(String code) {
        this.code = code;  // ✅ Assigne la valeur au champ
    }

    public List<Machine> getMachines() {
        return machines;  // ✅ Retourne la liste
    }

    public void setMachines(List<Machine> machines) {
        this.machines = machines;
    }
}