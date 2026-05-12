package com.example.demo.features.producto.controller;

import com.example.demo.core.entidades.Producto;
import com.example.demo.features.mail.service.EmailService;
import com.example.demo.features.producto.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/productos")
public class ProductoController {
    @Autowired
    private ProductoService productoService;

    @Autowired
    private EmailService emailService;

    @GetMapping("")
    @ResponseStatus(HttpStatus.OK)
    public List<Producto> findAll(){
      emailService.enviarCorreoElectronico("gio13.hedz@gmail.com","Ejecicio Web","Lorem ipsum dolor sit amet consectetur adipiscing elit, facilisi ligula magna leo elementum duis enim vivamus, tincidunt scelerisque curae potenti congue magnis. Habitasse inceptos tristique proin potenti torquent viverra nulla penatibus lobortis fermentum, volutpat himenaeos eu sollicitudin curae litora posuere quam congue fringilla, eros feugiat cras auctor tincidunt iaculis massa facilisis tempor. Scelerisque sociosqu malesuada aliquet aptent libero condimentum fermentum sem accumsan nec, class congue sagittis facilisi potenti nullam porttitor interdum dis, elementum faucibus vulputate eros cursus et pellentesque quisque tristique.\n" +
              "\n" +
              "Orci est ut ullamcorper eleifend mauris posuere ultrices ornare velit conubia nostra, potenti scelerisque vestibulum lacus lacinia senectus commodo dis quis curae. Quis eget orci etiam neque montes conubia tempor id convallis accumsan arcu leo aenean ultricies magna, suspendisse mi per maecenas non feugiat duis integer cubilia venenatis purus laoreet volutpat. Placerat tortor orci dignissim ac lacus, sollicitudin conubia erat eros mauris est, habitasse curabitur semper pharetra.");

        return  productoService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Producto findById(@PathVariable Long id){
        return  productoService.findById(id);
    }
    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public Producto create(@RequestBody Producto producto){
        return productoService.save(producto);
    }
    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id,@RequestBody Producto producto){
        Producto p = productoService.findById(id);
        p.setNombreProducto(producto.getNombreProducto());
        p.setDescripcionProducto(producto.getDescripcionProducto());
        p.setExistencia(producto.getExistencia());
        p.setPrecioProducto(producto.getPrecioProducto());
        p.setCreateAt(producto.getCreateAt());
        p.setIdCategoria(producto.getIdCategoria());
        return productoService.save(p);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        productoService.deleteById(id);
    }


}


