/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package univ.lome.epl.dad.boutique2.resources;

import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import univ.lome.epl.dad.boutique2.entites.Achat;
import univ.lome.epl.dad.boutique2.entites.Personne;
import univ.lome.epl.dad.boutique2.services.AchatService;
import univ.lome.epl.dad.boutique2.services.PersonneService;

/**
 *
 * @author jude
 */
public class AchatResource {
   private AchatService service = AchatService.getInstance();
    
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @POST
    public void ajouter(@BeanParam Achat a) {
        this.service.ajouter(a);
    }
    
    @PUT
    public void modifier (@BeanParam Achat a) {
        this.service.modifier(a);
    }
    
    @DELETE
    public void supprimer(@QueryParam("id") Integer id) {
        this.service.supprimer(id);
    }
    
    @GET
    public Achat trouver (@QueryParam("id") Integer id) {
        return this.service.trouver(id);
    }
    
    @Path("/all")
    @GET
    public List<Achat> lister() {
        return this.service.lister();
    }
    
    @Path("/count")
    @GET
    public int compter() {
        return this.service.count();
    }
 
}
