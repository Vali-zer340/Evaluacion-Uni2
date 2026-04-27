package cl.patrones.taller.u2.tienda.menu.impl;

import java.util.List;

import cl.patrones.taller.u2.tienda.menu.ItemMenu;

public class ItemMenuLink implements ItemMenu {

    private String texto;
    private String url;

    public ItemMenuLink(String texto, String url) {
        this.texto = texto;
        this.url = url;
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
        return List.of();
    }

    @Override
    public boolean tieneHijos() {
        return false;
    }

    @Override
    public String getSlug() {
        return "";
    }
}