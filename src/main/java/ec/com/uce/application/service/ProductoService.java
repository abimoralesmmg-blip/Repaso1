package ec.com.uce.application.service;


import java.util.List;

import ec.com.uce.application.interceptor.MedirTiempo;
import ec.com.uce.domain.model.Producto;
import ec.com.uce.infraestructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl productoRepositoryImpl;

    @MedirTiempo
    public void guardar (Producto producto){
        productoRepositoryImpl.persist(producto);
    }

    public List<Producto> buscarTodos(){
        return productoRepositoryImpl.findAll().list();
    }

    public Producto buscarPorId (Integer id){
        return productoRepositoryImpl.findById(id);
    }

    @MedirTiempo
    public void actualizar (Producto actualizado, Integer id){
        Producto base = buscarPorId(id);
        if( base != null){

            base.setNombre(actualizado.getNombre());
            base.setDescripcion(actualizado.getDescripcion());
            base.setPrecio(actualizado.getPrecio());
            base.setStock(actualizado.getStock());
        }
    }

    @MedirTiempo
    public void eliminar(Integer id) {
        productoRepositoryImpl.deleteById(id);
    }



}