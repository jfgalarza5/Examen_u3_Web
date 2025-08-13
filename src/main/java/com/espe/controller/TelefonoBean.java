package com.espe.controller;

import com.espe.dao.TelefonoDAO;
import com.espe.model.Telefono;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;

import java.util.List;

@Named
@SessionScoped
public class TelefonoBean implements Serializable {

    private Telefono telefono = new Telefono();
    private List<Telefono> listaTelefonos;
    private TelefonoDAO dao = new TelefonoDAO();

    public List<Telefono> getListaTelefonos() {
        if (listaTelefonos == null) {
            listaTelefonos = dao.listar();
        }
        return listaTelefonos;
    }

    public Telefono getTelefono() {
        return telefono;
    }

    public void setTelefono(Telefono telefono) {
        this.telefono = telefono;
    }

    public String guardar() {
        dao.guardar(telefono);
        listaTelefonos = dao.listar();
        telefono = new Telefono();
        return "index.xhtml?faces-redirect=true";
    }

    public String prepararEditar(int id) {
        telefono = dao.buscarPorId(id);
        return "editar.xhtml?faces-redirect=true";
    }

    public String actualizar() {
        dao.actualizar(telefono);
        listaTelefonos = dao.listar();
        telefono = new Telefono();
        return "index.xhtml?faces-redirect=true";
    }

    public void eliminar(int id) {
        dao.eliminar(id);
        listaTelefonos = dao.listar();
    }

    public String prepararNuevo() {
        telefono = new Telefono();
        return "nuevo.xhtml?faces-redirect=true";
    }
}
