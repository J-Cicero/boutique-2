/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univ.lome.epl.dad.boutique2.entites;

import jakarta.xml.bind.annotation.XmlRootElement;
import java.time.LocalDate;

/**
 *
 * @author jude
 */
@XmlRootElement
public class Employe extends Personne {
    
    private LocalDate dateNaissance;

    public Employe(LocalDate dateNaissance, Integer id, String nom, String prenom) {
        super(id, nom, prenom);
        this.dateNaissance = dateNaissance;
    }

    public Employe(Integer id, String nom, String prenom) {
        super(id, nom, prenom);
    }
    

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    @Override
    public String toString() {
        return "Employe{" + "dateNaissance= " + dateNaissance + '}';
    }
    
 
    
}
