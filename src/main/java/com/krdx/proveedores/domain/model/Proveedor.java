package com.krdx.proveedores.domain.model;

import java.util.UUID;

public class Proveedor {

    private UUID id;
    private String razonSocial;
    private String rucNif;
    private String contactoNombre;
    private String email;
    private String telefono;
    private boolean activo;

    private Proveedor() {
    }

    public static Proveedor of(String razonSocial, String rucNif, String contactoNombre,
            String email, String telefono) {
        Proveedor p = new Proveedor();
        p.id = UUID.randomUUID();
        p.razonSocial = razonSocial;
        p.rucNif = rucNif;
        p.contactoNombre = contactoNombre;
        p.email = email;
        p.telefono = telefono;
        p.activo = true;
        return p;
    }

    public void actualizar(String razonSocial, String rucNif, String contactoNombre,
            String email, String telefono) {
        if (razonSocial != null && !razonSocial.isBlank())
            this.razonSocial = razonSocial;
        if (rucNif != null && !rucNif.isBlank())
            this.rucNif = rucNif;
        if (contactoNombre != null)
            this.contactoNombre = contactoNombre;
        if (email != null)
            this.email = email;
        if (telefono != null)
            this.telefono = telefono;
    }

    public void actualizarEstado() {
        this.activo = !this.activo;
    }

    public UUID getId() {
        return id;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public String getRucNif() {
        return rucNif;
    }

    public String getContactoNombre() {
        return contactoNombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public void setRucNif(String rucNif) {
        this.rucNif = rucNif;
    }

    public void setContactoNombre(String contactoNombre) {
        this.contactoNombre = contactoNombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
