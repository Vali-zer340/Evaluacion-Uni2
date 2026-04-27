package cl.patrones.taller.u2.tienda.menu.impl;

import java.util.ArrayList;
import java.util.List;

import cl.patrones.taller.u2.tienda.menu.ItemMenu;

public class ItemMenuCategoria implements ItemMenu {

    private String texto;
    private String url;
    private List<ItemMenu> hijos = new ArrayList<>();
    private String slug;

    public ItemMenuCategoria(String texto, String url, String slug) {
        this.texto = texto;
        this.url = url;
        this.slug = slug;
    }

    public void addHijo(ItemMenu hijo) {
        hijos.add(hijo);
    }

    @Override
    public String getTexto() {
        return texto;
    }

    @Override
    public String getEnlace() {
        return url;
    }

    @Override
    public List<ItemMenu> getHijos() {
        return hijos;
    }

    @Override
    public boolean tieneHijos() {
        return !hijos.isEmpty();
    }

    @Override
    public String getSlug() {
        return slug;
    }
}
