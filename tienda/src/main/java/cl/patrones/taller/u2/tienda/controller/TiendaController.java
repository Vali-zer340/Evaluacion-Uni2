package cl.patrones.taller.u2.tienda.controller;

import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import cl.patrones.taller.u2.catalogo.repository.ClasificacionRepository;
import cl.patrones.taller.u2.catalogo.domain.Clasificacion;
import cl.patrones.taller.u2.bodegaje.domain.Producto;
import cl.patrones.taller.u2.bodegaje.repository.ProductoRepository;
import cl.patrones.taller.u2.catalogo.domain.Aviso;
import cl.patrones.taller.u2.catalogo.domain.Categoria;

@Controller
public class TiendaController {

    private final ProductoRepository productoRepository;
    private final ClasificacionRepository clasificacionRepository;

    public TiendaController(ProductoRepository productoRepository,
            ClasificacionRepository clasificacionRepository) {
        this.productoRepository = productoRepository;
        this.clasificacionRepository = clasificacionRepository;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        List<Producto> productos = productoRepository.findAll();

        List<Aviso> avisos = new ArrayList<>();

        for (Producto p : productos) {

            Aviso aviso = new Aviso();

            aviso.setTitulo(p.getNombre());
            aviso.setSku(p.getSku());
            aviso.setImagen(p.getImagen());
            aviso.setPrecio((long) (p.getCosto() * 1.3));

            int stockTotal = p.getStocks()
                    .stream()
                    .mapToInt(s -> s.getCantidad())
                    .sum();

            aviso.setStock(stockTotal);

            // 🔥 OBTENER CATEGORÍA REAL
            Clasificacion clasificacion = clasificacionRepository
                    .findFirstBySku(p.getSku())
                    .orElse(null);

            if (clasificacion != null) {
                aviso.setCategoria(clasificacion.getCategoria());
            }

            avisos.add(aviso);
        }

        model.addAttribute("avisos", avisos);

        return "inicio";
    }

    @GetMapping("/categoria/{categoriaId}/{slug}")
    public String categoria(
            @PathVariable Long categoriaId,
            @PathVariable String slug,
            Model model
    ) {

        List<Producto> productos = productoRepository.findAll();

        List<Aviso> avisos = new ArrayList<>();

        for (Producto p : productos) {

            Clasificacion clasificacion = clasificacionRepository
                    .findFirstBySku(p.getSku())
                    .orElse(null);

            // 🔥 FILTRO REAL
            if (clasificacion != null
                    && clasificacion.getCategoria().getId().equals(categoriaId)) {

                Aviso aviso = new Aviso();

                aviso.setTitulo(p.getNombre());
                aviso.setSku(p.getSku());
                aviso.setImagen(p.getImagen());
                aviso.setPrecio((long) (p.getCosto() * 1.3));

                int stockTotal = p.getStocks()
                        .stream()
                        .mapToInt(s -> s.getCantidad())
                        .sum();

                aviso.setStock(stockTotal);

                aviso.setCategoria(clasificacion.getCategoria());

                avisos.add(aviso);
            }
        }

        model.addAttribute("avisos", avisos);

        // importante para que no crashee la vista
        Categoria categoria = new Categoria();
        categoria.setId(categoriaId);
        categoria.setNombre("Categoría " + categoriaId);

        model.addAttribute("categoria", categoria);

        return "categoria";
    }
}
