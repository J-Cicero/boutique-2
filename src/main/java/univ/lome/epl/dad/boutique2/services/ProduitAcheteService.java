/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univ.lome.epl.dad.boutique2.services;

/**
 *
 * @author jude
 */
import java.util.ArrayList;
import java.util.List;
import univ.lome.epl.dad.boutique2.entites.ProduitAchete;

public final class ProduitAcheteService {

    private static final ProduitAcheteService instance = new ProduitAcheteService();
    private List<ProduitAchete> listes = new ArrayList<>();

    private ProduitAcheteService() {}

    public static ProduitAcheteService getInstance() {
        return instance;
    }

    public void ajouter(ProduitAchete produitAchete) {
        if (produitAchete != null) {
            listes.add(produitAchete);
        }
    }

    public void modifier(ProduitAchete produitAchete) {
        int index = listes.indexOf(produitAchete);
        if (index != -1) {
            listes.set(index, produitAchete);
        }
    }

  public void supprimer(Integer id) {
        for (ProduitAchete p : listes) {
            if (p.getId().equals(id)) {
                listes.remove(p);
                break;
            }
        }
    }

    public ProduitAchete trouver(Integer id) {
        for (ProduitAchete pa : listes) {
            if (pa.getId().equals(id)) {
                return pa;
            }
        }
        return null;
    }

    public List<ProduitAchete> lister() {
        return listes;
    }
    
    public int count(){
         return listes.size();
     }
}
