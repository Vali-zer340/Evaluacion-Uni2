package cl.patrones.taller.u2.tienda.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.repository.CategoriaRepository;
import cl.patrones.taller.u2.tienda.menu.ItemMenu;
import cl.patrones.taller.u2.tienda.menu.impl.ItemMenuCategoria;
import cl.patrones.taller.u2.tienda.menu.impl.ItemMenuLink;
import cl.patrones.taller.u2.tienda.menu.util.Slugger;

@ControllerAdvice
public class MenuControllerAdvice {

private final CategoriaRepository categoriaRepository;

public MenuControllerAdvice(CategoriaRepository categoriaRepository) {
    this.categoriaRepository = categoriaRepository;
}

   @ModelAttribute("menu")
public List<ItemMenu> menu() {

    List<ItemMenu> menu = new ArrayList<>();

    // Inicio
    menu.add(new ItemMenuLink("Inicio", "/"));

    // Categorías
    ItemMenuCategoria categoriasMenu = new ItemMenuCategoria("Categorías", "/categoria", "");

    List<Categoria> categorias = (List<Categoria>) categoriaRepository.findAll();

    // Crear mapa para organizar jerarquía
    Map<Long, ItemMenuCategoria> mapa = new HashMap<>();

    // Crear nodos
    for (Categoria cat : categorias) {
        String slug = Slugger.toSlug(cat.getNombre());

        ItemMenuCategoria item = new ItemMenuCategoria(
    cat.getNombre(),
    "/categoria/" + cat.getId() + "/" + slug,
    slug
);

        mapa.put(cat.getId(), item);
    }

    // Armar jerarquía
    for (Categoria cat : categorias) {
        ItemMenuCategoria item = mapa.get(cat.getId());

        if (cat.getPadre() != null) {
            ItemMenuCategoria padre = mapa.get(cat.getPadre().getId());
            padre.addHijo(item);
        } else {
            categoriasMenu.addHijo(item);
        }
    }

    menu.add(categoriasMenu);

    // Otros
    menu.add(new ItemMenuLink("Ubicación", "/ubicacion"));
    menu.add(new ItemMenuLink("Contacto", "/contacto"));

    return menu;
}
}