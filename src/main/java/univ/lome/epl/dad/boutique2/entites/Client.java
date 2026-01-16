/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univ.lome.epl.dad.boutique2.entites;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jude
 */
@XmlRootElement

public class Client extends Personne{
    
    public Client(Integer id, String nom, String prenom) {
        super(id, nom, prenom);
    }
    
    
}
