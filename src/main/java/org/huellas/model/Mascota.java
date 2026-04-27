package org.huellas.model;

public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private int clienteId;

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public Mascota(int clienteId, String raza, String especie, String nombre, int id) {
        this.clienteId = clienteId;
        this.raza = raza;
        this.especie = especie;
        this.nombre = nombre;
        this.id = id;
    }
}
