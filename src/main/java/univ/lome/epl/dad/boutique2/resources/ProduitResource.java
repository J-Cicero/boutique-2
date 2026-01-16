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
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import univ.lome.epl.dad.boutique2.entites.Produit;
import univ.lome.epl.dad.boutique2.services.ProduitService;


/**
 *
 * @author jude
 */

@Path("/produit")
public class ProduitResource {
    private ProduitService service = ProduitService.getInstance();
    
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @POST
    public void ajouter( Produit P) {
        this.service.ajouter(P);
    }
    
    @PUT
    public void modifier ( Produit P) {
        this.service.modifier(P);
    }
    
    @DELETE
    public void supprimer(@QueryParam("id") Integer id) {
        this.service.supprimer(id);
    }
    
    @Produces( {MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @GET
    public Produit trouver (@QueryParam("id") Integer id) {
        return this.service.trouver(id);
    }
    
    @Produces( {MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Path("/lister")
    @GET
    public List<Produit> lister() {
        return this.service.lister();
    }
    
    @Path("/count")
    @GET
    public int compter() {
        return this.service.count();
    }
}
