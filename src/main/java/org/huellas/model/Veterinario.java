package org.huellas.model;

public class Veterinario extends Usuario{

    private String especialidad;
    private String licencia;

    public Veterinario(int id, String nombre, String email, String passwordHash, String rol, String especialidad, String licencia) {
        super(id, nombre, email, passwordHash, rol);
        this.especialidad = especialidad;
        this.licencia = licencia;
    }

    public Veterinario(String especialidad, String licencia) {
        this.especialidad = especialidad;
        this.licencia = licencia;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
