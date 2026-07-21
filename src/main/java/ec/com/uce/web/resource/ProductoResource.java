package ec.com.uce.web.resource;

import java.util.List;

import ec.com.uce.application.service.ProductoService;
import ec.com.uce.domain.model.Producto;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path ("/productos")
public class ProductoResource {

    @Inject
    private ProductoService service;

    @Path("/guardar")
    @POST
    public void guardar(Producto producto) {
        service.guardar(producto);
    }

    @Path ("/todos")
    @GET
    public List <Producto> listarTodos(){
        return service.buscarTodos();
    }

    @Path("/porId/{id1}")
     @GET
    public Producto buscarPorId(@PathParam("id1") Integer id) {
        return service.buscarPorId(id);
    }

     
    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(Producto producto, @PathParam("id1") Integer id) {
        service.actualizar(producto, id);
    }

     
    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id) {
        service.eliminar(id);
    }
}
